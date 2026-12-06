package naughtyvoices.naughty.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import naughtyvoices.naughty.models.UserModel.SessionUser;


@ControllerAdvice
public class GlobalModelAttributes {

    @ModelAttribute("loggedInUser")
    public SessionUser loggedInUser(HttpSession session) {
        return session != null
                ? (SessionUser) session.getAttribute("user")
                : null;
    }

    @ModelAttribute("isAdmin")
    public boolean isAdmin(HttpSession session) {
        SessionUser user = loggedInUser(session);
        return user != null && "ADMIN".equals(user.role());
    }

    @ModelAttribute("isTeacher")
    public boolean isTeacher(HttpSession session) {
        SessionUser user = loggedInUser(session);
        return user != null && "TEACHERS".equals(user.role());
    }

    @ModelAttribute("isStudent")
    public boolean isStudent(HttpSession session) {
        SessionUser user = loggedInUser(session);
        return user != null && "STUDENTS".equals(user.role());
    }
}
