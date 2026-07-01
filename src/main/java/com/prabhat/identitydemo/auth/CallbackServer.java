package com.prabhat.identitydemo.auth;
import com.prabhat.identitydemo.auth.TokenService;

import com.prabhat.identitydemo.util.QueryStringParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.Map;


public class CallbackServer {

    private HttpServer server;
    private boolean started = false;
    private boolean codeProcessed = false;



    public void start() {

        if (started) {
            return;
        }

        try {

            server = HttpServer.create(new InetSocketAddress(8080), 0);

            server.createContext("/", new CallbackHandler());

            server.setExecutor(null);

            server.start();

            started = true;

            System.out.println("Callback Server started on http://localhost:8080");

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }
    public void stop() {

        if (server != null) {

            server.stop(0);

            server = null;

            started = false;

            codeProcessed = false;

            System.out.println("Callback Server Stopped");

        }

    }

    class CallbackHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            String query = exchange.getRequestURI().getQuery();

            // Ignore browser favicon request
            if (query == null) {

                exchange.sendResponseHeaders(204, -1);
                return;

            }

            Map<String, String> parameters =
                    QueryStringParser.parse(query);

            System.out.println("\n========== CALLBACK ==========");

            parameters.forEach((k, v) ->
                    System.out.println(k + " = " + v));

            String code = parameters.get("code");

            if (code != null && !codeProcessed) {

                codeProcessed = true;

                TokenService tokenService = new TokenService();

                tokenService.exchangeAuthorizationCode(code);

            }

            String response =
                    """
                            <html>
                            <body style="font-family:Arial;text-align:center;margin-top:50px;">
                                <h2> Authentication Successful</h2>
                                <p>You can close this window.</p>
                            </body>
                            </html>
                            """;

            exchange.sendResponseHeaders(200, response.getBytes().length);

            try (OutputStream os = exchange.getResponseBody()) {

                os.write(response.getBytes());

            }
            stop();
        }
    }

}