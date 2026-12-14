package naughtyvoices.naughty.models;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import naughtyvoices.naughty.utilities.SqlConnection;

@Component
public class EventModel {
    public Integer id;
    public String event_name;
    public String description;
    public String place_name;
    public String address;
    public String created_by;
    public String event_datetime;
    public String create_date;

    // Constructor empty
    public EventModel() {
    }


    // Constructor get the id
    public EventModel(Integer id) {
        this.id = id;
    }

    public EventModel(String event_name, String description, String place_name,
                  String address, String created_by, String event_datetime) {
        this.event_name = event_name;
        this.description = description;
        this.place_name = place_name;
        this.address = address;
        this.created_by = created_by;
        this.event_datetime = event_datetime;
    }

    public EventModel(Integer id, String event_name, String description, String place_name,
                  String address, String created_by, String event_datetime) {
        this.id = id;
        this.event_name = event_name;
        this.description = description;
        this.place_name = place_name;
        this.address = address;
        this.created_by = created_by;
        this.event_datetime = event_datetime;
    }


    public String registrarEvento() {
        String sql = "{call sp_create_event(?,?,?,?,?,?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement insert = conn.prepareCall(sql)) {

            Integer creatorId;
            if (created_by == null || created_by.isBlank()) {
                creatorId = 12;
            } else {
                creatorId = Integer.valueOf(created_by.trim());
            }

            insert.setString(1, event_name);
            insert.setString(2, description);
            insert.setString(3, place_name);
            insert.setString(4, address);
            insert.setInt(5, creatorId);
            insert.setString(6, event_datetime);
            insert.execute();

            return "1";

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println(e);
            return "Error: " + e.getMessage();
        }
    }


    public static List<EventModel> listAllEvents() {
        List<EventModel> allEvents = new ArrayList<>();
        String sql = "{call sp_obtain_events()}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                EventModel event = new EventModel();
                event.id = rs.getInt("id");
                event.event_name = rs.getString("event_name");
                event.description = rs.getString("description");
                event.place_name = rs.getString("place_name");
                event.address = rs.getString("address");
                event.created_by = rs.getString("created_by");
                event.event_datetime = rs.getString("event_datetime");
                allEvents.add(event);
            }

        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
        }
        return allEvents;
    }


    public static List<EventModel> filtrarEventos(Integer id, String name,
            String place, String date) {
        String n = name.trim().toLowerCase();
        String p = place.trim().toLowerCase();

        return listAllEvents().stream()
            .filter(e -> id == null || id.equals(e.id))
            .filter(e -> n.isEmpty() || (e.event_name != null && e.event_name.toLowerCase().contains(n)))
            .filter(e -> p.isEmpty() || (e.place_name != null && e.place_name.toLowerCase().contains(p)))
            .filter(e -> date.isEmpty() || (e.event_datetime != null && e.event_datetime.startsWith(date)))
            .toList();
    }


    public static EventModel getEventById(Integer id) {
        String sql = "{call get_event_by_id(?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement stmt = conn.prepareCall(sql)) {
                stmt.setInt(1, id);

                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        return new EventModel(
                            rs.getInt("id"),
                            rs.getString("event_name"),
                            rs.getString("description"),
                            rs.getString("place_name"),
                            rs.getString("address"),
                            rs.getString("created_by"),
                            rs.getString("event_datetime")
                        );
                    }
                }

            } catch (Exception e) {
                e.printStackTrace(); // or logger.error("Error consultando evento {}", id, e);
                throw new RuntimeException("Error consultando evento " + id, e);
            }
        return null;
    }


    public String actualizarEvento() {
        String sql = "{call update_event(?,?,?,?,?,?,?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement update = conn.prepareCall(sql)) {
            update.setInt(1, id);
            update.setString(2, event_name);
            update.setString(3, description);
            update.setString(4, place_name);
            update.setString(5, address);

            String formattedDateTime = event_datetime.replace('T', ' ');

            if (formattedDateTime.length() == 16) { // "yyyy-MM-dd HH:mm"
                formattedDateTime += ":00";
            }

            update.setString(6, formattedDateTime);
            update.setString(7, created_by);

            int rowsAffected = update.executeUpdate();

            if (rowsAffected > 0) {
                return "Event Successfully Updated";
            }
            
            return "No event found to update";

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("SQL error: " + e.getMessage());
            return "Detalles del error: " + e.getMessage();
        }
    }

}
