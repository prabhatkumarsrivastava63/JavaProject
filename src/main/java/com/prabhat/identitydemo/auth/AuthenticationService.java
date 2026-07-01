package com.prabhat.identitydemo.auth;

import java.util.UUID;

import com.prabhat.identitydemo.model.UserSession;
import com.prabhat.identitydemo.util.PKCEUtil;

public class AuthenticationService {

    private CallbackServer callbackServer;

    public AuthenticationService() {

        callbackServer = new CallbackServer();

    }

    public void login() {

        callbackServer.start();

        String verifier = PKCEUtil.generateCodeVerifier();

        UserSession session = UserSession.getInstance();

        session.setCodeVerifier(verifier);

        String challenge = PKCEUtil.generateCodeChallenge(verifier);

        String state = UUID.randomUUID().toString();

        session.setState(state);

        String nonce = UUID.randomUUID().toString();

        String authorizationUrl =
                AuthorizationUrlBuilder.build(
                        state,
                        nonce,
                        challenge);

        System.out.println("\nOpening browser...");
        System.out.println(authorizationUrl);

        BrowserLauncher.open(authorizationUrl);

    }
}