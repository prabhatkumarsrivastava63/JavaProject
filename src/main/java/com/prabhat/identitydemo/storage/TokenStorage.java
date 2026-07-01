package com.prabhat.identitydemo.storage;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.Files;


public class TokenStorage {

    private static final String TOKEN_FILE =
            System.getProperty("user.home")
                    + "/.identitydemo/token.json";


    private static final Path path =
            Paths.get(TOKEN_FILE);
    public static void saveRefreshToken(String refreshToken) {

        try {

            Files.createDirectories(path.getParent());

            Files.writeString(path, refreshToken);

            System.out.println("Refresh Token saved to : " + path);

        }
        catch (IOException e) {

            e.printStackTrace();

        }


    }
    public static String loadRefreshToken() {

        try {

            if (!Files.exists(path)) {

                return null;

            }

            return Files.readString(path);

        }

        catch (IOException e) {

            e.printStackTrace();

            return null;

        }


    }
    public static void deleteRefreshToken() {

        try {

            Files.deleteIfExists(path);

            System.out.println("Refresh Token Deleted");

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

}

