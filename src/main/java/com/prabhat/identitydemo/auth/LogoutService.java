package com.prabhat.identitydemo.auth;

import com.prabhat.identitydemo.model.UserSession;
import com.prabhat.identitydemo.storage.TokenStorage;

public class LogoutService {

    public void logout() {

        UserSession.getInstance().clearSession();

        TokenStorage.deleteRefreshToken();

        System.out.println("Logout Successful");

    }

}