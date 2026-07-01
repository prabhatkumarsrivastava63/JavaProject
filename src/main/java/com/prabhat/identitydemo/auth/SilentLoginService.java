package com.prabhat.identitydemo.auth;

import javax.swing.SwingUtilities;

import com.prabhat.identitydemo.model.UserSession;
import com.prabhat.identitydemo.storage.TokenStorage;
import com.prabhat.identitydemo.ui.NavigationManager;

public class SilentLoginService {

    public void start() {

        String refreshToken = TokenStorage.loadRefreshToken();

        if (refreshToken != null) {

            System.out.println("Refresh Token Found");

            UserSession.getInstance().setRefreshToken(refreshToken);

            TokenService tokenService = new TokenService();

            tokenService.refreshAccessToken();

        } else {

            System.out.println("No Refresh Token Found");

            SwingUtilities.invokeLater(() -> {

                NavigationManager.showLogin();

            });

        }

    }

}