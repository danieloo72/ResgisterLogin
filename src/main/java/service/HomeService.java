package service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HomeService {

    private final static Gson gson = new Gson();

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
}
