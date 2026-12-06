package naughtyvoices.naughty.models;

import org.springframework.stereotype.Component;

import naughtyvoices.naughty.utilities.SqlConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Component
public class FormularioModel {

    // CLASE PREGUNTA
    public static class Pregunta {
        public Long id;
        public String enunciado;
        public List<String> opciones;
        public String respuestaCorrecta;
        public String nivel;

        public Pregunta() {
            
        }

        public Pregunta(Long id, String enunciado, List<String> opciones, String respuestaCorrecta, String nivel) {
            this.id = id;
            this.enunciado = enunciado;
            this.opciones = opciones;
            this.respuestaCorrecta = respuestaCorrecta;
            this.nivel = nivel;
        }

        public Pregunta(String enunciado, List<String> opciones, String respuestaCorrecta, String nivel) {
            this.enunciado = enunciado;
            this.opciones = opciones;
            this.respuestaCorrecta = respuestaCorrecta;
            this.nivel = nivel;
        }
    }


    // CLASE RESULTADO (Atributos públicos y constructor)
    public static class Resultado {
        public Integer user_id;
        public int puntaje;
        public String nivelDeterminado;
        public String status;
        public LocalDateTime fecha;

        public Resultado(Integer user_id, int puntaje, String nivelDeterminado, String status) {
            this.user_id = user_id;
            this.puntaje = puntaje;
            this.nivelDeterminado = nivelDeterminado;
            this.status = status;
            this.fecha = LocalDateTime.now();
        }
    }


    // MÉTODO: Obtener Preguntas (Usa JDBC Nativo)
    public List<Pregunta> obtenerPreguntas() {
        List<Pregunta> preguntas = new ArrayList<>();
        String sql = "{call sp_obtener_preguntas_aleatorias()}";

        try (Connection conn = SqlConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql);
             ResultSet resultSet = stmt.executeQuery()) {

            while (resultSet.next()) {
                Pregunta pregunta = new Pregunta(
                    resultSet.getLong(1),
                    resultSet.getString(2),
                    List.of(resultSet.getString(3), resultSet.getString(4), resultSet.getString(5), resultSet.getString(6)),
                    resultSet.getString(7),
                    resultSet.getString(8)
                );
                preguntas.add(pregunta);
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return preguntas;
    }


    public List<Pregunta> listingQuestions() {
        List<Pregunta> preguntas = new ArrayList<>();
        String sql = "{call sp_obtener_preguntas()}";

        try (Connection conn = SqlConnection.getConnection();
             CallableStatement stmt = conn.prepareCall(sql);
             ResultSet resultSet = stmt.executeQuery()) {

            while (resultSet.next()) {
                Pregunta pregunta = new Pregunta(
                    resultSet.getLong(1),
                    resultSet.getString(2),
                    List.of(resultSet.getString(3), resultSet.getString(4), resultSet.getString(5), resultSet.getString(6)),
                    resultSet.getString(7),
                    resultSet.getString(8)
                );
                preguntas.add(pregunta);
            }

        } catch (SQLException e) {
            System.err.println(e);
        }

        return preguntas;
    }


    // MÉTODO: Evaluar y Guardar (Usa Store Procedure)
    public Resultado evaluarYGuardar(int user_id, Map<String,String> respuestas) {
        // Conteo rápido de aciertos
        int puntaje = (int) obtenerPreguntas().stream()
                .filter(p -> String.valueOf(p.respuestaCorrecta).equals(respuestas.get("pregunta_" + p.id)))
                .count();

        String nivel = (puntaje >= 9) ? "B2" : (puntaje >= 7) ? "B1" : (puntaje >= 4) ? "A2" : "A1";
        String status = (puntaje >= 5) ? "APROBADO_EXITOSO" : "REQUIERE_REFUERZO";

        Resultado resultado = new Resultado(user_id, puntaje, nivel, status);

        String sql = "{call sp_guardar_resultado(?, ?, ?, ?)}";

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement update = conn.prepareCall(sql)) {
                
                update.setInt(1, user_id);
                update.setInt(2, puntaje);
                update.setString(3, nivel);
                update.setString(4, status);
                update.execute();

            } catch (SQLException e) {
                System.err.println(e);
            }
            
        return resultado;
    }


    public Resultado evaluar(int User_id, Map<String, String> respuestas) {
        // Conteo rápido de aciertos
        int puntaje = (int) obtenerPreguntas().stream()
                .filter(p -> String.valueOf(p.respuestaCorrecta).equals(respuestas.get("pregunta_" + p.id)))
                .count();

        String nivel = (puntaje >= 9) ? "B2" : (puntaje >= 7) ? "B1" : (puntaje >= 4) ? "A2" : "A1";
        String status = (puntaje >= 5) ? "APROBADO_EXITOSO" : "REQUIERE_REFUERZO";

        return new Resultado(User_id, puntaje, nivel, status);
    }


    public boolean registrarPregunta(Pregunta pregunta) {
        String sql = "{CALL sp_registrar_pregunta(?, ?, ?, ?, ?, ?, ?)}";

        // Determinar el índice de la opción correcta (0-3)
        int respuesta = -1;
        List<String> ops = pregunta.opciones;

        if (ops.get(0).equals(pregunta.respuestaCorrecta))      respuesta = 0;
        else if (ops.get(1).equals(pregunta.respuestaCorrecta)) respuesta = 1;
        else if (ops.get(2).equals(pregunta.respuestaCorrecta)) respuesta = 2;
        else if (ops.get(3).equals(pregunta.respuestaCorrecta)) respuesta = 3;

        if (respuesta == -1) {
            System.err.println("respuestaCorrecta no coincide con ninguna opción: "
                    + pregunta.respuestaCorrecta);
            return false;   // mejor no insertar datos inconsistentes
        }

        try (Connection conn = SqlConnection.getConnection();
            CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, pregunta.enunciado);
            cstmt.setString(2, ops.get(0));   // opcion_a
            cstmt.setString(3, ops.get(1));   // opcion_b
            cstmt.setString(4, ops.get(2));   // opcion_c
            cstmt.setString(5, ops.get(3));   // opcion_d
            cstmt.setInt(6, respuesta);
            cstmt.setString(7, pregunta.nivel);

            cstmt.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    

}