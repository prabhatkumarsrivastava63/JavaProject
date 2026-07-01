package com.prabhat.identitydemo.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class JwtDecoder {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void printClaims(String token, String title) {

        try {

            if (token == null || token.isBlank()) {

                System.out.println(title + " is NULL");
                return;

            }

            String[] parts = token.split("\\.");

            if (parts.length != 3) {

                System.out.println("Invalid JWT");
                return;

            }

            String payload = new String(
                    Base64.getUrlDecoder().decode(parts[1]),
                    StandardCharsets.UTF_8);

            Object json = mapper.readValue(payload, Object.class);

            String prettyJson =
                    mapper.writerWithDefaultPrettyPrinter()
                            .writeValueAsString(json);

            System.out.println();
            System.out.println("======================================");
            System.out.println(title);
            System.out.println("======================================");
            System.out.println(prettyJson);

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public static JsonNode getClaims(String token) {

        try {

            String[] parts = token.split("\\.");

            String payload = new String(
                    Base64.getUrlDecoder().decode(parts[1]),
                    StandardCharsets.UTF_8);

            return mapper.readTree(payload);

        }

        catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    public static long getExpiry(String token) {

        return getClaims(token)
                .get("exp")
                .asLong();

    }
}