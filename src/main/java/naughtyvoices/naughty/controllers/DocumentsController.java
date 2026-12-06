package naughtyvoices.naughty.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import naughtyvoices.naughty.models.DocumentsModel;
import naughtyvoices.naughty.models.UserModel.SessionUser;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import naughtyvoices.naughty.utilities.AuthorizationUtil;


@Controller 
public class DocumentsController {

    private final DocumentsModel documentsModel;
    private final UserController userController;

    @Value("${app.upload.directory}")
    private String uploadDirectory;

    public DocumentsController(
            DocumentsModel documentsModel,
            UserController userController) {

        this.documentsModel = documentsModel;
        this.userController = userController;
    }


    @GetMapping("/loadDocs")
    public String loadDocuments(
            HttpSession session,
            RedirectAttributes redirectAttrs) {

        if (!AuthorizationUtil.hasRole(session, AuthorizationUtil.UserRole.ADMIN)
            && !AuthorizationUtil.hasRole(session, AuthorizationUtil.UserRole.TEACHERS)) {

            redirectAttrs.addFlashAttribute("error", "You are not authorized to access this page"
            );

            return "redirect:/";
        }

        return "users/LoadTeacherDocs";
    }


    @PostMapping("/LoadTeacherDocs")
    public String LoadTeacherDocs(
            @RequestParam("file_to_load") MultipartFile file,
            @RequestParam("document_name") String documentName,
            HttpSession session, 
            RedirectAttributes redirectAttrs) {
            
        SessionUser user = (SessionUser) session.getAttribute("user");

        if (!AuthorizationUtil.hasRole(session, AuthorizationUtil.UserRole.TEACHERS)) {
            redirectAttrs.addFlashAttribute("error", "You are not authorized to access this page"
            );
            return "redirect:/";
        }

        Integer user_id = user.id();

        String result = documentsModel.loadDocument(
            user_id,
            documentName,
            file,
            uploadDirectory
        );

        if (result.startsWith("Document uploaded successfully")) {
            redirectAttrs.addFlashAttribute("mensajeExito", "Document uploaded successfully");
            return "redirect:/";

        } else {
            redirectAttrs.addFlashAttribute("error", result);
            return "redirect:/loadDocs";
        }
    }

    
    /*
    registerDocument()
    getDocumentsByTeacher()
    getPendingDocuments()
    approveDocument()
    rejectDocument()
    */
}
