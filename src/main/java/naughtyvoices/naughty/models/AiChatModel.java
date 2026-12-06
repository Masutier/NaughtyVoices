package naughtyvoices.naughty.models;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import naughtyvoices.naughty.utilities.SqlConnection;

public class AiChatModel {
    private Integer user_id;
    private String aiusername;
    private String ainame;
    private String aivoice;

    // Constructor empty
    public AiChatModel() {

    }

    
    // Constructor get all data 
    public AiChatModel(Integer user_id, String aiusername, String ainame, String aivoice) {
        
        this.user_id = user_id;
        this.aiusername = aiusername;
        this.ainame = ainame;
        this.aivoice = aivoice;
    }

    public String configAiChat() {
        String sql = "{call register_aichat(?,?,?,?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement insert = conn.prepareCall(sql)) {
                insert.setInt(1, user_id);
                insert.setString(2, aiusername);
                insert.setString(3, ainame);
                insert.setString(4, aivoice);
                insert.execute();

            return "Ai configurada exitosamente";

        } catch (SQLException e) {
            e.printStackTrace();
            return "Detalles del error: " + e.getMessage();
        }
    }
    
}
