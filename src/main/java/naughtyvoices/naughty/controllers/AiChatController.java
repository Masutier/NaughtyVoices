package naughtyvoices.naughty.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import naughtyvoices.naughty.models.AiChatModel;
import naughtyvoices.naughty.models.UserModel.SessionUser;

@Controller
public class AiChatController {

    @GetMapping("/confaichat")
    public String confAiForm() {
        return "aichat/aichatconf";
    }


    @PostMapping("/processChat")
    public String aiChatConf(
            @RequestParam("user_id") int user_id,
            @RequestParam String aiusername,
            @RequestParam String ainame,
            @RequestParam String aivoice,
            HttpSession session,
            RedirectAttributes redirectAttrs,
            Model model) {

        SessionUser user = (SessionUser) session.getAttribute("user");

        AiChatModel aichat = new AiChatModel(user.id(), aiusername, ainame, aivoice);
        String result = aichat.configAiChat();

        if (result != null &&
            result.startsWith("AI chat configurado exitosamente")) {
            model.addAttribute("mensaje", result);
        } else {
            model.addAttribute("error", result);
        }

        return "aichat/chat";
    }
}
