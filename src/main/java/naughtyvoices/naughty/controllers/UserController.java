package naughtyvoices.naughty.controllers;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import naughtyvoices.naughty.models.UserModel;
import naughtyvoices.naughty.utilities.AuthorizationUtil;
import naughtyvoices.naughty.utilities.AuthorizationUtil.UserRole;


@Controller
public class UserController {

    @GetMapping("/register")
    public String registerForm() {
        return "users/register";
    }


    @PostMapping("/register")
    public String registrar(
            @RequestParam String name,
            @RequestParam String lastname,
            @RequestParam String tipo_doc,
            @RequestParam String document,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam String email,
            @RequestParam String language,
            @RequestParam String level,
            @RequestParam String role,
            @RequestParam String status,
            @RequestParam String password,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (email.isBlank() || password.isBlank() || document.isBlank()) {
            model.addAttribute("error",
                    "Email, Document and password are required");
            return "users/register";
        }

        UserModel user = new UserModel();
        user.name = name;
        user.lastname = lastname;
        user.tipo_doc = tipo_doc;
        user.document = document;
        user.phone = phone;
        user.address = address;
        user.email = email;
        user.language = language;
        user.level = level;
        user.role = role;
        
        if ("TEACHERS".equals(user.role)) {
            user.status = "STANDBY";
        } else {
            user.status = "ACTIVE";
        }

        user.active = true;
        user.setPassword(password);

        String result = user.registrarUsuario();

        if (result.startsWith("You were successfully registered")) {
            redirectAttributes.addFlashAttribute(
                "mensajeExito", "You were successfully registered");
            return "redirect:/login";
        } else {
            redirectAttributes.addFlashAttribute(
                "error", "Something went wrong, try again");
            return "redirect:/register";
        }
    }


    @GetMapping("/login")
    public String loginForm() {
        return "users/login";
    }


    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes,
            Model model) {

        UserModel user = UserModel.login(email, password);

        if (user == null) {
            model.addAttribute("error", "Invalid email or password");
            return "users/login";
        }

        // Destroy session if exist
        HttpSession existingSession = request.getSession(false);
        if (existingSession != null) {
            existingSession.invalidate();
        }
        
        HttpSession session = request.getSession(true);

        session.setAttribute("user", user.toSessionUser());

        redirectAttributes.addFlashAttribute(
                "mensajeExito", "Your login was successful");

        if ("STANDBY".equals(user.status)) {
            return "redirect:/loadDocs";
        }

        return "redirect:/";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttrs) {
        session.invalidate();
        redirectAttrs.addFlashAttribute("error", "You have logout successful");
        return "redirect:/login";
    }


    @GetMapping("/allUsers")
    public String listAllUsers(
            @RequestParam(required = false) Integer id,
            @RequestParam(defaultValue = "") String document,
            @RequestParam(defaultValue = "") String email,
            @RequestParam(required = false) Boolean active,
            Model model,
            HttpSession session,
            RedirectAttributes redirectAttrs) {

        if (!AuthorizationUtil.hasRole(session, UserRole.ADMIN)
                && !AuthorizationUtil.hasRole(session, UserRole.TEACHERS)) {
            redirectAttrs.addFlashAttribute(
                "error", "You are not authorized to access this page");
            return "redirect:/";
        }

        model.addAttribute("allUsers",
                UserModel.filtrarUsuarios(id, document, email, active));

        // Para que el formulario conserve lo que se buscó
        model.addAttribute("fId", id);
        model.addAttribute("fDocument", document);
        model.addAttribute("fEmail", email);
        model.addAttribute("fActive", active);

        return "users/userslist";
    }


    @GetMapping("/editUser")
    public String showEditForm(
            @RequestParam Integer id, 
            Model model, 
            HttpSession session, 
            RedirectAttributes redirectAttrs) {

        if (!AuthorizationUtil.hasRole(session, UserRole.ADMIN)) {
            redirectAttrs.addFlashAttribute(
                "error", "You are not authorized to access this page"
            );
            return "redirect:/";
        }

        UserModel userToEdit = UserModel.getUserById(id);

        if (userToEdit == null) {
            model.addAttribute("error", "User not found");
            return "users/userslist";
        }

        model.addAttribute("user", userToEdit);
        return "users/userEdit";
    }

    
    @PostMapping("/updateUser")
    public String updateUser(
            @RequestParam Integer id,
            @RequestParam String name,
            @RequestParam String lastname,
            @RequestParam String tipo_doc,
            @RequestParam String document,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam String email,
            @RequestParam String language,
            @RequestParam String level,
            @RequestParam String role,
            @RequestParam String status,
            @RequestParam boolean active,
            RedirectAttributes redirectAttrs,
            Model model) {

        UserModel user = new UserModel();
        user.id = id;
        user.name = name;
        user.lastname = lastname;
        user.tipo_doc = tipo_doc;
        user.document = document;
        user.phone = phone;
        user.address = address;
        user.email = email;
        user.language = language;
        user.level = level;
        user.role = role;
        user.status = status;
        user.active = active;

        String result = user.actualizarUsuario();

        if (result.startsWith("User Successfully Updated")) {
            redirectAttrs.addFlashAttribute("success", result);
            return "redirect:/allUsers";
        } else {
            model.addAttribute("error", result);
            model.addAttribute("user", user);
            return "redirect:/allUsers";
        }
    }


    @GetMapping("/deleteUser")
    public String deleteUser(
            @RequestParam Integer id,
            HttpSession session, 
            RedirectAttributes redirectAttrs) {

        if (!AuthorizationUtil.hasRole(session, UserRole.ADMIN)) {

            redirectAttrs.addFlashAttribute(
                "error", "You are not authorized to access this page"
            );

            return "redirect:/";
        }

        UserModel.desactivarUsuario(id);
        return "redirect:/allUsers";
    }



}

