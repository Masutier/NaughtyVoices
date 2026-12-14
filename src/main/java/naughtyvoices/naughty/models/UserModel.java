package naughtyvoices.naughty.models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import naughtyvoices.naughty.utilities.PasswordUtil;
import naughtyvoices.naughty.utilities.SqlConnection;


public class UserModel {
    public Integer id;
    public String name;
    public String lastname;
    public String tipo_doc;
    public String document;
    public String phone;
    public String address;
    public String email;
    public String language;
    public String level;
    public String role;
    public String status;
    public boolean active;
    private String password; // never exposed via getter to templates


    // Constructor empty
    public UserModel() {
    }


    // Constructor get the document
    public UserModel(String document) {
        this.document = document;
    }


    // Constructor get the email
    public UserModel(String email, boolean buscarPorCorreo) {
        this.email = email;
    }


    // Constructor for login
    public UserModel(Integer id, String name, String email, String password,
                 String role, String status, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.status = status;
        this.active = active;
    }


    // Constructor get all data 
    public UserModel(String name, String lastname, String tipo_doc, String document, String phone, 
        String address, String email, String language, String level, String role, String status, 
        boolean active, String password) {
            
        this.name = name;
        this.lastname = lastname;
        this.tipo_doc = tipo_doc;
        this.document = document;
        this.phone = phone;
        this.address = address;
        this.email = email;
        this.language = language;
        this.level = level;
        this.role = role;
        this.status = status;
        this.active = active;
        this.password = password;
    }


    // Inner SessionUser record
    public record SessionUser(
        Integer id,
        String name,
        String document,
        String email,
        String role,
        String status
    ) {}

    public SessionUser toSessionUser() {
        return new SessionUser(
            this.id,
            this.name,
            this.document,
            this.email,
            this.role,
            this.status
        );
    }


    // Getter and setter on UserModel
    public String getRole() {
        return role;
    }


    public void setRole(String role) {
        this.role = role;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public String registrarUsuario() {
        String sql = "{call register_user(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement insert = conn.prepareCall(sql)) {
                
            insert.setString(1, name);
            insert.setString(2, lastname);
            insert.setString(3, tipo_doc);
            insert.setString(4, document);
            insert.setString(5, phone);
            insert.setString(6, address);
            insert.setString(7, email);
            insert.setString(8, language);
            insert.setString(9, level);
            insert.setString(10, role);
            insert.setString(11, status);
            insert.setBoolean(12, active);
            insert.setString(13, PasswordUtil.hash(password));
            insert.registerOutParameter(14, java.sql.Types.SMALLINT);
            insert.execute();

            if (!insert.wasNull()) {
                return "You were successfully registered";
            }
            return "Something went wrong, try again";

        } catch (SQLException e) {
            e.printStackTrace();
            return "Detalles del error: " + e.getMessage();
        }
    }

    
    public static UserModel login(String email, String password) {
        String sql = "{call login(?)}";

        try (Connection conn = SqlConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    if (!rs.getBoolean("active")) {
                        return null;
                    }

                    String storedPassword = rs.getString("password");
                    if (!PasswordUtil.matches(password, storedPassword)) {
                        return null;
                    }

                    UserModel user = new UserModel();

                    user.id = rs.getInt("id");
                    user.name = rs.getString("name");
                    user.email = rs.getString("email");
                    user.document = rs.getString("document");
                    user.role = rs.getString("role");
                    user.status = rs.getString("status");
                    user.active = rs.getBoolean("active");

                    return user;
                }
            }
        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
        }

        return null;
    }


    public static List<UserModel> listAllUsers() {
        List<UserModel> allUsers = new ArrayList<>();
        String sql = "{call get_all_users()}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                UserModel user = new UserModel();
                user.id = rs.getInt("id");
                user.name = rs.getString("name");
                user.lastname = rs.getString("lastname");
                user.tipo_doc = rs.getString("tipo_doc");
                user.document = rs.getString("document");
                user.phone = rs.getString("phone");
                user.address = rs.getString("address");
                user.email = rs.getString("email");
                user.language = rs.getString("language");
                user.level = rs.getString("level");
                user.role = rs.getString("role");
                user.status = rs.getString("status");
                user.active = rs.getBoolean("active");
                allUsers.add(user);
            }

        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
        }

        return allUsers;
    }


    // Filtro multicriterio: los criterios vacíos no filtran
    public static List<UserModel> filtrarUsuarios(Integer id, String document,
            String email, Boolean active) {
            String doc = document.trim();
            String mail = email.trim().toLowerCase();

        return listAllUsers().stream()
            .filter(u -> id == null || id.equals(u.id))
            .filter(u -> doc.isEmpty() || (u.document != null && u.document.contains(doc)))
            .filter(u -> mail.isEmpty() || (u.email != null && u.email.toLowerCase().contains(mail)))
            .filter(u -> active == null || u.active == active)
            .toList();
    }


    public static UserModel getUserById(Integer id) {
        String sql = "{call get_user_by_id(?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                UserModel user = new UserModel();
                    user.id = rs.getInt("id");
                    user.name = rs.getString("name");
                    user.lastname = rs.getString("lastname");
                    user.tipo_doc = rs.getString("tipo_doc");
                    user.document = rs.getString("document");
                    user.phone = rs.getString("phone");
                    user.address = rs.getString("address");
                    user.email = rs.getString("email");
                    user.language = rs.getString("language");
                    user.level = rs.getString("level");
                    user.role = rs.getString("role");
                    user.status = rs.getString("status");
                    user.active = rs.getBoolean("active");

                    return user;
                }
            }

        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
        }

        return null;
    }


    public String actualizarUsuario() {
        if (id == null) {
            return "User ID is required to update";
        }

        String sql = "{call update_user(?,?,?,?,?,?,?,?,?,?,?,?,?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement update = conn.prepareCall(sql)) {
                update.setInt(1, id);
                update.setString(2, name);
                update.setString(3, lastname);
                update.setString(4, tipo_doc);
                update.setString(5, document);
                update.setString(6, phone);
                update.setString(7, address);
                update.setString(8, email);
                update.setString(9, language);
                update.setString(10, level);
                update.setString(11, role);
                update.setString(12, status);
                update.setBoolean(13, Boolean.TRUE.equals(active));
                        
                int rowsAffected = update.executeUpdate();
                if (rowsAffected > 0) {
                    return "User Successfully Updated";
                }
                return "No user found to update";

        } catch (SQLException e) {
            e.printStackTrace();
            return "Detalles del error: " + e.getMessage();
        }
    }


    public static String desactivarUsuario(Integer id) {
        String sql = "{call deactivate_user(?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql)) {
                
                stmt.setInt(1, id);
                stmt.execute();
                return "User Eliminated";

        } catch (SQLException e) {
            e.printStackTrace();
            return "Detalles del error: " + e.getMessage();
        }
    }

}