package naughtyvoices.naughty.controllers;

import naughtyvoices.naughty.models.FormularioModel;
import naughtyvoices.naughty.models.FormularioModel.Pregunta;
import naughtyvoices.naughty.models.FormularioModel.Resultado;
import naughtyvoices.naughty.models.UserModel.SessionUser;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import java.util.List;
import java.util.Map;


@Controller
public class FormularioController {

    private final FormularioModel FormularioModel;
    private final UserController userController;

    public FormularioController(FormularioModel FormularioModel) {
        this.FormularioModel = FormularioModel;
        this.userController = new UserController();
    }


    @GetMapping("/formulario")
    public String inicio() {
        return "formulario/formulario";
    }


    @GetMapping("/empezar")
    public String testReal(Model model) {
        model.addAttribute("preguntas", FormularioModel.obtenerPreguntas());
        return "formulario/test_real";
    }


    @PostMapping("/evaluar")
    public String evaluar(
        @RequestParam Map<String, 
        String> allParams, 
        HttpSession session,
        Model model) {

        if (session == null ||
            session.getAttribute("user") == null) {

            return "redirect:/login";
        }

        SessionUser usuario = (SessionUser) session.getAttribute("user");
        Integer User_id = usuario.id();
        Resultado resultado = FormularioModel.evaluarYGuardar(User_id, allParams);
        model.addAttribute("resultado", resultado);

        return "formulario/resultado";
    }


    @GetMapping("/createQuestion")
    public String createQuestionForm() {
        return "formulario/createQuestion";
    }


    @PostMapping("/createQuestion")
    public String createQuestion(
        @RequestParam String enunciado,
        @RequestParam String opcion_a,
        @RequestParam String opcion_b,
        @RequestParam String opcion_c,
        @RequestParam String opcion_d,
        @RequestParam String respuestaCorrecta,
        @RequestParam String nivel,
        @RequestParam(defaultValue = "false") boolean other,
        Model model,
        RedirectAttributes redirectAttributes) {

        if (enunciado.isBlank() || opcion_a.isBlank() || opcion_b.isBlank() || 
            opcion_c.isBlank() || opcion_d.isBlank() || respuestaCorrecta.isBlank() || nivel.isBlank()) {
            
            model.addAttribute("error", "All the spaces are required");
            return "formulario/createQuestion";
        }

        FormularioModel.Pregunta pregunta = new FormularioModel.Pregunta(
            null,
            enunciado,
            List.of(opcion_a, opcion_b, opcion_c, opcion_d),
            respuestaCorrecta,
            nivel
        );

        new FormularioModel().registrarPregunta(pregunta);
        redirectAttributes.addFlashAttribute("mensajeExito", "The registration was successful");

        if (other) {
            // Redirects to the GET /createQuestion route so the form clears and displays mensajeExito
            return "redirect:/createQuestion";
        }
        return "main/index";
    }


    @GetMapping("/listingQuestions")
    public String listAllQuestions(Model model) {
        List<Pregunta> allQuestions = FormularioModel.listingQuestions();

        model.addAttribute("allQuestions", allQuestions);

        return "formulario/questionsList";
    }


}

