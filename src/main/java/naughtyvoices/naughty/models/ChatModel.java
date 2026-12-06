package naughtyvoices.naughty.models;

public class ChatModel {
    public String mensajeUsuario;
    public String respuestaIA;

    public ChatModel() {
    }

    public ChatModel(String mensajeUsuario, String respuestaIA) {
        this.mensajeUsuario = mensajeUsuario;
        this.respuestaIA = respuestaIA;
    }
}
