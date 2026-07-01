package com.prabhat.identitydemo.ui;

import javax.swing.*;
import java.awt.*;
import com.prabhat.identitydemo.auth.AuthenticationService;

public class LoginFrame extends JFrame {

    private JButton loginButton;
    private JLabel statusLabel;
    private AuthenticationService authenticationService;

    public LoginFrame() {

        authenticationService = new AuthenticationService();

        initializeUI();

    }

    private void initializeUI() {

        setTitle("Identity Demo");

        setSize(500,350);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Microsoft Entra ID Authentication");

        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton = new JButton("Sign in with Microsoft");

        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusLabel = new JLabel("Status : Not Authenticated");

        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalGlue());

        centerPanel.add(title);

        centerPanel.add(Box.createRigidArea(new Dimension(0,20)));

        centerPanel.add(loginButton);

        centerPanel.add(Box.createRigidArea(new Dimension(0,20)));

        centerPanel.add(statusLabel);

        centerPanel.add(Box.createVerticalGlue());

        add(centerPanel);

        loginButton.addActionListener(e -> {

            authenticationService.login();

        });

        setVisible(true);


    }

    public void close() {

        dispose();

    }

}