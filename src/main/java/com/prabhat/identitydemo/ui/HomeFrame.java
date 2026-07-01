package com.prabhat.identitydemo.ui;

import javax.swing.*;
import java.awt.*;

import com.prabhat.identitydemo.auth.LogoutService;
import com.prabhat.identitydemo.ui.LoginFrame;

public class HomeFrame extends JFrame {

    public HomeFrame(String userName) {

        setTitle("Identity Demo");
        setSize(500,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel welcomeLabel =
                new JLabel(
                        "Welcome " + userName,
                        SwingConstants.CENTER);

        welcomeLabel.setFont(
                new Font("Arial", Font.BOLD,22));

        JButton logoutButton =
                new JButton("Logout");

        logoutButton.addActionListener(e -> {

            LogoutService logoutService = new LogoutService();

            logoutService.logout();

            NavigationManager.showLogin();

        });

        JPanel panel =
                new JPanel(new BorderLayout());

        panel.add(
                welcomeLabel,
                BorderLayout.CENTER);

        panel.add(
                logoutButton,
                BorderLayout.SOUTH);

        add(panel);

        setVisible(true);

    }

}