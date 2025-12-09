package br.com.infnet.viacep;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class ViaCepResponseHelper {
    static HttpClient client = HttpClient.newHttpClient();

    public static HttpResponse<String> GetResponse(String cep) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format("https://viacep.com.br/ws/%s/json", cep)))
                .GET()
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public static HttpResponse<String> GetResponse(String uf, String cidade, String logradouro) throws IOException,
            InterruptedException {
        String cidadeEncoded = URLEncoder.encode(cidade, StandardCharsets.UTF_8)
                .replace("+", "%20");
        String logradouroEncoded = URLEncoder.encode(logradouro, StandardCharsets.UTF_8)
                .replace("+", "%20");

        String url = String.format("https://viacep.com.br/ws/%s/%s/%s/json/", uf, cidadeEncoded, logradouroEncoded);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
