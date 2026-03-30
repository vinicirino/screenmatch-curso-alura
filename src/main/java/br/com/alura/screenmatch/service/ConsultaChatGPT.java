package br.com.alura.screenmatch.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaChatGPT {

    public static String obterTraducao(String texto) {
        try {
            String apiKey = System.getenv("${OPEN_APIKEY}");

            String body = """
                {
                  "model": "gpt-4o-mini",
                  "messages": [
                    {"role": "user", "content": "Traduza para português: %s"}
                  ]
                }
                """.formatted(texto);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpClient client = HttpClient.newHttpClient();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao chamar API", e);
        }
    }
}


//("");
