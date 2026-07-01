package com.prabhat.identitydemo.auth;

import com.prabhat.identitydemo.model.UserSession;
import com.prabhat.identitydemo.util.JwtDecoder;

import java.time.Instant;

public class TokenManager {

    private final TokenService tokenService =
            new TokenService();

    public String getValidAccessToken() {

        UserSession session =
                UserSession.getInstance();

        if (session.getAccessToken() == null) {

            return null;

        }

        if (isAccessTokenExpired()) {

            System.out.println();
            System.out.println("Access Token Expired");
            System.out.println("Refreshing Access Token...");

            tokenService.refreshAccessToken();

        }

        return UserSession.getInstance()
                .getAccessToken();

    }

    private boolean isAccessTokenExpired() {

        long expiry =
                JwtDecoder.getExpiry(
                        UserSession.getInstance()
                                .getAccessToken());

        long currentTime =
                Instant.now().getEpochSecond();

        return currentTime >= (expiry - 60);

    }

}