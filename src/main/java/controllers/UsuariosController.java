package controllers;

import com.google.gson.JsonObject;
import com.sun.net.httpserver.HttpExchange;
import service.UsuariosService;

import java.io.IOException;
import java.io.OutputStream;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;

public class UsuariosController {

    private final HttpClient client = HttpClient.newHttpClient();

    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        if (method.equalsIgnoreCase("OPTIONS")) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        try {

            String apiUrl;

            if (path.equals("/usuarios/register")) {
                JsonObject result = UsuariosService.getInformacion(path, client, exchange);
                sendResponse(exchange, 200, result.toString());
                return;
            }

//            if (path.equals("/usuarios/login")) {
//                JsonObject result = UsuariosService.getInformacion(path, client);
//                sendResponse(exchange, 200, result.toString());
//                return;
//            }

            sendResponse(exchange, 404, "Endpoint usuarios no válido");

        } catch (Exception e) {
            sendResponse(exchange, 500, "Error llamando al RegisterLogin");
        }
    }

    private static void sendResponse(HttpExchange exchange, int status, String body) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
