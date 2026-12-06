package naughtyvoices.naughty.controllers;

import jakarta.servlet.http.HttpSession;

import naughtyvoices.naughty.models.ChatModel;
import naughtyvoices.naughty.models.UserModel.SessionUser;
import naughtyvoices.naughty.utilities.SqlConnection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.time.Duration;
import java.util.List;
import java.util.Map;

/**
 * Chat con Groq.
 * Usa RestClient de Spring en vez de importar Jackson directamente:
 * Spring Boot 4 trae Jackson 3 (paquete tools.jackson) y así el código
 * no depende de qué versión de Jackson haya instalada.
 */
@Controller
public class ChatController {

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.model}")
    private String modelName;

    private final RestClient restClient;

    public ChatController() {
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory();
        factory.setReadTimeout(Duration.ofSeconds(30));

        this.restClient = RestClient.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .requestFactory(factory)
                .build();
    }


    @GetMapping("/chat")
    public String mostrarChat(HttpSession session, RedirectAttributes redirectAttrs) {
        if (session.getAttribute("user") == null) {
            redirectAttrs.addFlashAttribute("error", "Please log in first");
            return "redirect:/login";
        }
        return "aichat/chat";
    }


    @PostMapping("/enviar-chat")
    public String procesarChat(
            @RequestParam("mensaje") String mensaje,
            HttpSession session,
            RedirectAttributes redirectAttrs,
            Model model) {

        SessionUser user = (SessionUser) session.getAttribute("user");
        if (user == null) {
            redirectAttrs.addFlashAttribute("error", "Please log in first");
            return "redirect:/login";
        }

        try {
            String reglas = """
                Eres el asistente virtual oficial de Naughty Voices.
                REGLAS ESTRICTAS:
                1. SOLO debes responder dudas relacionadas con este proyecto de aprendizaje interactivo y de idiomas.
                2. Tienes estrictamente prohibido responder sobre temas sexuales, violencia, groserías o temas ajenos al proyecto.
                3. Si el usuario pregunta algo fuera del tema o usa lenguaje inapropiado, responde educadamente:
                   "Lo siento, solo puedo ayudarte con temas relacionados con Naughty Voices."
                """;

            Map<String, Object> bodyMap = Map.of(
                "model", modelName,
                "messages", List.of(
                    Map.of("role", "system", "content", reglas),
                    Map.of("role", "user", "content", mensaje)
                ),
                "temperature", 0.7
            );

            // Si Groq responde con error (401, 429, 500...) RestClient lanza una excepción.
            Map<?, ?> response = restClient.post()
                    .uri("/chat/completions")
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(bodyMap)
                    .retrieve()
                    .body(Map.class);

            String respuestaIA = extraerRespuesta(response);

            // Misma conexión que usa el resto del proyecto (no requiere DataSource de Spring).
            try (Connection con = SqlConnection.getConnection();
                 CallableStatement stmt = con.prepareCall("{CALL sp_guardar_mensaje(?, ?, ?)}")) {
                stmt.setInt(1, user.id());
                stmt.setString(2, mensaje);
                stmt.setString(3, respuestaIA);
                stmt.execute();
            }

            model.addAttribute("chat", new ChatModel(mensaje, respuestaIA));

        } catch (Exception e) {
            // El detalle va a la consola; al usuario solo un mensaje genérico.
            e.printStackTrace();
            model.addAttribute("chat", new ChatModel(mensaje,
                    "Ocurrió un error al procesar el mensaje. Inténtalo de nuevo en un momento."));
        }

        return "aichat/chat";
    }


    // Respuesta de Groq: { "choices": [ { "message": { "content": "..." } } ] }
    private String extraerRespuesta(Map<?, ?> response) {
        if (response == null || !(response.get("choices") instanceof List<?> choices) || choices.isEmpty()) {
            throw new IllegalStateException("Respuesta vacía o inesperada de Groq");
        }
        if (!(choices.get(0) instanceof Map<?, ?> first) || !(first.get("message") instanceof Map<?, ?> message)) {
            throw new IllegalStateException("Formato inesperado en la respuesta de Groq");
        }
        return String.valueOf(message.get("content"));
    }
}