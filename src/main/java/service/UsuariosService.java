package service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.sun.net.httpserver.HttpExchange;
import org.example.ConnectionBBDD;

import java.io.IOException;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuariosService {

    private final static Gson gson = new Gson();
    private int id;
    private String nombre;
    private String email;
    private String password;

    public static JsonObject getInformacion(String path, HttpClient client, HttpExchange exchange) throws IOException, InterruptedException {

        JsonObject jsonRaiz = new JsonObject();

        if (path.endsWith("/register")) {
            String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
            );
            System.out.println(body);
            jsonRaiz = gson.fromJson(body, JsonObject.class);

            String nombre = jsonRaiz.get("nombre").getAsString();
            String email = jsonRaiz.get("email").getAsString();
            String password = jsonRaiz.get("password").getAsString();

            System.out.println(nombre);
            System.out.println(email);
            System.out.println(password);
        }
        return jsonRaiz;
    }

    public void insertarUsuario(int id, String nombre, String email, String password) {
        String sql = "INSERT INTO usuarios (id, nombre, email, password) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionBBDD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.setString(2, nombre);
            stmt.setString(3, email);
            stmt.setString(4, password);
            stmt.executeUpdate();

            System.out.println("ID del usuario insertado: " + id);
            System.out.println("Nombre del usuario insertado: " + nombre);
            System.out.println("Email del usuario insertado: " + email);
            System.out.println(" Contraseña del usuario insertada: " + password);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
