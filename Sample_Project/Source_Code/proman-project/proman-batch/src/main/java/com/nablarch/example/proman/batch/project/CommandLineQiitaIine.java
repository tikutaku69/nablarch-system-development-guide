package com.nablarch.example.proman.batch.project;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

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
//        System.out.println(response.body());

        ObjectMapper mapper = new ObjectMapper();

        // JSON文字列 → JsonNodeに変換
        JsonNode root = mapper.readTree(response.body());

        // 配列なのでループ
        for (JsonNode item : root) {
            String title = item.get("title").asText();
            String urla = item.get("url").asText();

            System.out.println("title: " + title);
            System.out.println("url: " + urla);
        }
    }
}
