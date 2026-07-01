package com.prabhat.identitydemo.auth;

import java.awt.Desktop;
import java.net.URI;

public class BrowserLauncher {

    public static void open(String url) {

        try {

            if (!Desktop.isDesktopSupported()) {
                throw new RuntimeException("Desktop API is not supported.");
            }

            Desktop desktop = Desktop.getDesktop();

            if (!desktop.isSupported(Desktop.Action.BROWSE)) {
                throw new RuntimeException("Browse action is not supported.");
            }

            desktop.browse(new URI(url));

        } catch (Exception ex) {

            throw new RuntimeException("Failed to open browser.", ex);

        }

    }

}