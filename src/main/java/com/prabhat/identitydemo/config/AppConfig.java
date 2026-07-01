package com.prabhat.identitydemo.config;

public class AppConfig {

    // Entra Configuration
    public static final String TENANT_ID = "33fd79e9-5260-4314-a990-78207a4a7673";

    public static final String CLIENT_ID = "e37fe26d-f0e1-4c21-98ca-21175725e63a";

    public static final String REDIRECT_URI = "http://localhost:8080";

    public static final String AUTHORITY =
            "https://login.microsoftonline.com/" + TENANT_ID;

    public static final String SCOPES =
            "openid profile offline_access User.Read";

    public static final String TOKEN_ENDPOINT =
            AUTHORITY + "/oauth2/v2.0/token";

    public static final String GRAPH_ME =
            "https://graph.microsoft.com/v1.0/me";

}