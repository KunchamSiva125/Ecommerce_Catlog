package com.ecommerce.ui;

import com.ecommerce.controller.UserController;
import com.ecommerce.util.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

/**
 * Login screen designed to match the mockup.
 */
public class LoginFrame extends JFrame {

    private JTextField usernameField; // We use username field as Email
    private JPasswordField passwordField;
    private final UserController userController;

    public LoginFrame() {
        this.userController = new UserController();
        setTitle(Constants.APP_TITLE + " - Login");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setResizable(false);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(Color.WHITE);

        // LEFT PANEL - Branding & Illustration
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(79, 70, 229)); // Indigo
        leftPanel.setBorder(new EmptyBorder(60, 60, 20, 60));

        JLabel welcomeLabel = new JLabel("<html>Welcome to <b>AppMart.</b></html>");
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("<html>The Largest Wholesale<br>Marketplace.</html>");
        subtitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea descArea = new JTextArea(
                "One-stop wholesale business solution of imported\nproducts. We ensure product quality, on time delivery\nand hassle free service.");
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descArea.setForeground(new Color(224, 231, 255)); // Light indigo tint
        descArea.setEditable(false);
        descArea.setOpaque(false);
        descArea.setBorder(new EmptyBorder(20, 0, 20, 0));
        descArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel statsLabel = new JLabel("20k+ buyers joined with us, now it's your turn");
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statsLabel.setForeground(new Color(199, 210, 254)); // Softer indigo tint
        statsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(welcomeLabel);
        leftPanel.add(subtitleLabel);
        leftPanel.add(descArea);
        leftPanel.add(statsLabel);
        leftPanel.add(Box.createVerticalGlue());

        // Add illustration
        try {
            URL resource = getClass().getResource("/auth_hero.png");
            if (resource != null) {
                ImageIcon originalIcon = new ImageIcon(resource);
                Image scaled = originalIcon.getImage().getScaledInstance(300, 250, Image.SCALE_SMOOTH);
                JLabel imageLabel = new JLabel(new ImageIcon(scaled));
                imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
                leftPanel.add(imageLabel);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        mainPanel.add(leftPanel);

        // RIGHT PANEL - Login Form
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 40, 10, 40);
        gbc.weightx = 1.0;

        // "Log in" Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel loginTitle = new JLabel("Log in", SwingConstants.CENTER);
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        loginTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        rightPanel.add(loginTitle, gbc);

        // Email Field
        gbc.gridy = 2;
        usernameField = new JTextField();
        usernameField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Username"));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        rightPanel.add(usernameField, gbc);

        // Password Field
        gbc.gridy = 3;
        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Password"));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        rightPanel.add(passwordField, gbc);

        // Remember me & Forgot Password
        gbc.gridy = 4;
        JPanel optionsPanel = new JPanel(new BorderLayout());
        JCheckBox rememberBox = new JCheckBox("Remember me");
        rememberBox.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JLabel forgotLbl = new JLabel("Forgot Password?");
        forgotLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotLbl.setForeground(Color.GRAY);

        optionsPanel.add(rememberBox, BorderLayout.WEST);
        optionsPanel.add(forgotLbl, BorderLayout.EAST);
        rightPanel.add(optionsPanel, gbc);

        // Login Button
        gbc.gridy = 5;
        gbc.insets = new Insets(20, 40, 10, 40); // extra top padding
        JButton loginBtn = new JButton("Log in");
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setBackground(new Color(79, 70, 229));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBorder(new EmptyBorder(10, 0, 10, 0));
        loginBtn.setFocusPainted(false);
        loginBtn.setOpaque(true);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(this::handleLogin);
        rightPanel.add(loginBtn, gbc);

        // Sign Up Link
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 40, 10, 40);
        JLabel signUpLbl = new JLabel("<html>New to AppMart? <font color='#4f46e5'>Sign Up free</font></html>",
                SwingConstants.CENTER);
        signUpLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        signUpLbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signUpLbl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new RegisterFrame().setVisible(true);
                dispose();
            }
        });
        rightPanel.add(signUpLbl, gbc);

        mainPanel.add(rightPanel);
        add(mainPanel);
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText(); // Using username field for the input
        String password = new String(passwordField.getPassword());

        com.ecommerce.model.User loggedInUser = userController.login(username, password);

        if (loggedInUser != null) {
            LandingFrame landing = new LandingFrame(loggedInUser);
            landing.setExtendedState(JFrame.MAXIMIZED_BOTH);
            landing.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
