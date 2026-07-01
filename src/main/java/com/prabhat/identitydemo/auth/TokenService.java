package com.prabhat.identitydemo.auth;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import com.prabhat.identitydemo.model.GraphUser;
import com.prabhat.identitydemo.storage.TokenStorage;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.prabhat.identitydemo.config.AppConfig;
import com.prabhat.identitydemo.model.TokenResponse;
import com.prabhat.identitydemo.model.UserSession;
import com.prabhat.identitydemo.ui.NavigationManager;
import com.prabhat.identitydemo.util.JwtDecoder;

import javax.swing.*;

public class TokenService {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    private final ObjectMapper mapper = new ObjectMapper();

    public void exchangeAuthorizationCode(String code) {

        System.out.println("******** NEW TOKEN SERVICE ********");

        try {

            UserSession session = UserSession.getInstance();

            String requestBody =
                    "client_id=" + encode(AppConfig.CLIENT_ID)
                            + "&grant_type=authorization_code"
                            + "&code=" + encode(code)
                            + "&redirect_uri=" + encode(AppConfig.REDIRECT_URI)
                            + "&code_verifier=" + encode(session.getCodeVerifier());

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(URI.create(AppConfig.TOKEN_ENDPOINT))
                            .header("Content-Type", "application/x-www-form-urlencoded")
                            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                            .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("\nHTTP Status : " + response.statusCode());

            if (response.statusCode() != 200) {

                System.out.println(response.body());
                return;

            }

            TokenResponse tokenResponse =
                    mapper.readValue(response.body(), TokenResponse.class);

            session.setAccessToken(
                    tokenResponse.getAccessToken());

            session.setRefreshToken(
                    tokenResponse.getRefreshToken());

            session.setIdToken(
                    tokenResponse.getIdToken());

            TokenStorage.saveRefreshToken(
                    tokenResponse.getRefreshToken());

            System.out.println();
            System.out.println("===== TOKENS STORED IN SESSION =====");
            System.out.println("Access Token  : "
                    + (session.getAccessToken() != null));

            System.out.println("Refresh Token : "
                    + (session.getRefreshToken() != null));

            System.out.println("ID Token      : "
                    + (session.getIdToken() != null));

            System.out.println("\nToken response received successfully.");

            JwtDecoder.printClaims(
                    tokenResponse.getAccessToken(),
                    "ACCESS TOKEN CLAIMS");

            JwtDecoder.printClaims(
                    tokenResponse.getIdToken(),
                    "ID TOKEN CLAIMS");

            GraphService graphService = new GraphService();

            GraphUser user =
                    graphService.getCurrentUser();

            if (user != null) {

                System.out.println();

                System.out.println("===== CURRENT USER =====");

                System.out.println("Name : " + user.getDisplayName());

                System.out.println("UPN  : " + user.getUserPrincipalName());

                System.out.println("ID   : " + user.getId());

                System.out.println("Opening HomeFrame...");

                SwingUtilities.invokeLater(() -> {
                    NavigationManager.showHome(user.getDisplayName());
                });

            }
            //refreshAccessToken();

        } catch (IOException | InterruptedException e) {

            e.printStackTrace();

        }

    }

    public void refreshAccessToken() {

        try {

            UserSession session = UserSession.getInstance();

            System.out.println();

            System.out.println("===== REFRESH TOKEN FLOW =====");

            System.out.println("Refresh Token Available : "

                    + (session.getRefreshToken() != null));

            String requestBody =
                    "client_id=" + encode(AppConfig.CLIENT_ID)
                            + "&grant_type=refresh_token"
                            + "&refresh_token=" + encode(session.getRefreshToken());
            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(URI.create(AppConfig.TOKEN_ENDPOINT))
                            .header("Content-Type", "application/x-www-form-urlencoded")
                            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                            .build();
            HttpResponse<String> response =
                    httpClient.send(
                            request,
                            HttpResponse.BodyHandlers.ofString());
            System.out.println("HTTP Status : " + response.statusCode());

            System.out.println();

            System.out.println(response.body());
            TokenResponse tokenResponse =
                    mapper.readValue(response.body(), TokenResponse.class);
            session.setAccessToken(tokenResponse.getAccessToken());

            session.setRefreshToken(tokenResponse.getRefreshToken());

            session.setIdToken(tokenResponse.getIdToken());
            TokenStorage.saveRefreshToken(
                    tokenResponse.getRefreshToken());
            System.out.println();

            System.out.println("New Access Token Stored");

            JwtDecoder.printClaims(
                    tokenResponse.getAccessToken(),
                    "REFRESHED ACCESS TOKEN");

            JwtDecoder.printClaims(
                    tokenResponse.getIdToken(),
                    "REFRESHED ID TOKEN");

            GraphService graphService = new GraphService();

            GraphUser user = graphService.getCurrentUser();

            if (user != null) {

                System.out.println();
                System.out.println("===== CURRENT USER =====");
                System.out.println("Name : " + user.getDisplayName());
                System.out.println("UPN  : " + user.getUserPrincipalName());
                System.out.println("ID   : " + user.getId());

                SwingUtilities.invokeLater(() ->
                        NavigationManager.showHome(user.getDisplayName()));

            }





        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

    private String encode(String value) {

        return URLEncoder.encode(value, StandardCharsets.UTF_8);

    }

}