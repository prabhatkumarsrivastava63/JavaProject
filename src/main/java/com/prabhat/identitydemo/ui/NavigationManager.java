package com.prabhat.identitydemo.ui;

import javax.swing.JFrame;

public class NavigationManager {

    private static JFrame currentFrame;

    public static void showLogin() {

        if (currentFrame != null) {
            currentFrame.dispose();
        }

        currentFrame = new LoginFrame();

    }

    public static void showHome(String userName) {

        if (currentFrame != null) {
            currentFrame.dispose();
        }

        currentFrame = new HomeFrame(userName);

    }

}