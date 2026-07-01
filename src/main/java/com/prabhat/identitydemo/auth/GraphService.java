package com.prabhat.identitydemo.auth;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prabhat.identitydemo.model.GraphUser;

public class GraphService {

    private final HttpClient httpClient =
            HttpClient.newHttpClient();
    private final ObjectMapper mapper =
            new ObjectMapper();

    public GraphUser getCurrentUser() {
        TokenManager tokenManager =
                new TokenManager();

        String accessToken =
                tokenManager.getValidAccessToken();

        if (accessToken == null) {

            System.out.println("No Access Token Available");

            return null;

        }

        try {

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(URI.create("https://graph.microsoft.com/v1.0/me"))
                            .header("Authorization", "Bearer " + accessToken)
                            .GET()
                            .build();

            HttpResponse<String> response =
                    httpClient.send(
                            request,
                            HttpResponse.BodyHandlers.ofString());

            System.out.println();
            System.out.println("========== GRAPH RESPONSE ==========");
            System.out.println("HTTP Status : " + response.statusCode());
            System.out.println(response.body());
            GraphUser user =
                    mapper.readValue(
                            response.body(),
                            GraphUser.class);
            return user;

        }

        catch (IOException | InterruptedException e) {

            e.printStackTrace();

            return null;

        }


    }


}