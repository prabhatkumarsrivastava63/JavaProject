package com.prabhat.identitydemo.model;

public class UserSession {

    private static final UserSession INSTANCE = new UserSession();

    private String codeVerifier;

    private String state;

    private String accessToken;

    private String refreshToken;

    private String idToken;

    private UserSession() {

    }

    public static UserSession getInstance() {

        return INSTANCE;

    }

    public String getCodeVerifier() {

        return codeVerifier;

    }

    public void setCodeVerifier(String codeVerifier) {

        this.codeVerifier = codeVerifier;

    }

    public String getState() {

        return state;

    }

    public void setState(String state) {

        this.state = state;

    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getIdToken() {
        return idToken;
    }

    public void setIdToken(String idToken) {
        this.idToken = idToken;
    }

    public void clearSession() {

        accessToken = null;
        refreshToken = null;
        idToken = null;

        System.out.println("User Session Cleared");

    }

}