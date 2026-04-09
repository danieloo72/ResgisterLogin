package service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.example.ConnectionBBDD;
import org.example.Main;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuariosService {

    private final static Gson gson = new Gson();
    private int id;
    private String nombre;
    private String email;
    private String password;

    public static JsonObject getInformacion(String path, HttpClient client) throws IOException, InterruptedException {

        if (path.endsWith("/register")) {
//            path = register;

        } else if (path.endsWith("/login")) {
//            path = login;

            String urlRequest = getRequest(path, client);
            JsonObject jsonRaiz = gson.fromJson(urlRequest, JsonObject.class);
            JsonArray results = jsonRaiz.getAsJsonArray("results");



            return jsonRaiz;
        }
        return null;
    }
    public static String getRequest(String path, HttpClient client) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(path)).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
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
