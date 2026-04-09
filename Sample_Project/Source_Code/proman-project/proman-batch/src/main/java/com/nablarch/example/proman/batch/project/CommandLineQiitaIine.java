package com.nablarch.example.proman.batch.project;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CommandLineQiitaIine {
    public static void main(String[] args) throws IOException, InterruptedException {
        // qiitaAPIから情報取得
        String url = "https://qiita.com/api/v2/items?query=java&per_page=5";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        System.out.println("Hello, World!");
    }
}
