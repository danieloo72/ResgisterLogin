//package controllers;
//
//import com.google.gson.JsonArray;
//import com.google.gson.JsonObject;
//import com.sun.net.httpserver.HttpExchange;
//import org.example.HttpClientDog;
//
//import java.io.IOException;
//import java.io.OutputStream;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.nio.charset.StandardCharsets;
//
//public class DogsController {
//
//    private final HttpClient client = HttpClient.newHttpClient();
//
//    public void handle(HttpExchange exchange) throws IOException {
//        String method = exchange.getRequestMethod();
//        String path = exchange.getRequestURI().getPath();
//
//        if (method.equalsIgnoreCase("OPTIONS")) {
//            exchange.sendResponseHeaders(204, -1);
//            return;
//        }
//
//        try {
//
//            String apiUrl;
//
//            if (path.equals("/dogs/list")) {
//                apiUrl = "https://dog.ceo/api/breeds/list/all";
//                HttpRequest request = HttpRequest.newBuilder(URI.create(apiUrl)).GET().build();
//
//                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//                System.out.println(response.body());
//
//
//                sendResponse(exchange, 200, response.body());
//                return;
//            }
//
//            if (path.equals("/dogs/subRazas")) {
//                apiUrl = "https://dog.ceo/api/breeds/list/all";
//                HttpRequest request = HttpRequest.newBuilder(URI.create(apiUrl)).GET().build();
//
//                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//                System.out.println(response.body());
//
//                JsonObject result = HttpClientDog.getDogList(response.body());
//
//                sendResponse(exchange, 200, result.toString());
//                return;
//            }
//
//            if (path.equals("/dogs/random")) {
//                apiUrl = "https://dog.ceo/api/breeds/image/random";
//                HttpRequest request = HttpRequest.newBuilder(URI.create(apiUrl)).GET().build();
//
//                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//                System.out.println(response.body());
//
//
//                sendResponse(exchange, 200, response.body());
//                return;
//
//            }
//
//            if (path.equals("/dogs/random5")) {
//                apiUrl = "https://dog.ceo/api/breeds/image/random/5";
//                HttpRequest request = HttpRequest.newBuilder(URI.create(apiUrl)).GET().build();
//
//                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//                System.out.println(response.body());
//
//                sendResponse(exchange, 200, response.body());
//                return;
//            }
//
//            if (path.startsWith("/dogs/img/")) {
//                String response = HttpClientDog.getImages(path, client);
//                sendResponse(exchange, 200, response);
//                return;
//            }
//
//            sendResponse(exchange, 404, "Endpoint dogs no válido");
//
//        } catch (Exception e) {
//            sendResponse(exchange, 500, "Error llamando a la API dogs");
//        }
//    }
//
//    private static void sendResponse(HttpExchange exchange, int status, String body) throws IOException {
//        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
//        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
//        exchange.sendResponseHeaders(status, bytes.length);
//        try (OutputStream os = exchange.getResponseBody()) {
//            os.write(bytes);
//        }
//    }
//}
