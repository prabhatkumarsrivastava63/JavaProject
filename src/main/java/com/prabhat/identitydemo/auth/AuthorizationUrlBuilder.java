package com.prabhat.identitydemo.auth;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.prabhat.identitydemo.config.AppConfig;

public class AuthorizationUrlBuilder {

    public static String build(String state,
                               String nonce,
                               String codeChallenge) {

        return AppConfig.AUTHORITY
                + "/oauth2/v2.0/authorize"
                + "?client_id=" + url(AppConfig.CLIENT_ID)
                + "&response_type=code"
                + "&redirect_uri=" + url(AppConfig.REDIRECT_URI)
                + "&response_mode=query"
                + "&scope=" + url(AppConfig.SCOPES)
                + "&state=" + url(state)
                + "&nonce=" + url(nonce)
                + "&code_challenge=" + url(codeChallenge)
                + "&code_challenge_method=S256";

    }

    private static String url(String value) {

        return URLEncoder.encode(value, StandardCharsets.UTF_8);

    }

}