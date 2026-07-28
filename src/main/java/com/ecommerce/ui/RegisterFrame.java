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
 * Registration screen designed to match the mockup style.
 */
public class RegisterFrame extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JComboBox<String> roleComboBox;
    
    private final UserController userController;

    public RegisterFrame() {
        this.userController = new UserController();
        setTitle(Constants.APP_TITLE + " - Register");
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

        JTextArea descArea = new JTextArea("One-stop wholesale business solution of imported\nproducts. We ensure product quality, on time delivery\nand hassle free service.");
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descArea.setForeground(new Color(224, 231, 255)); // Light indigo tint
        descArea.setEditable(false);
        descArea.setOpaque(false);
        descArea.setBorder(new EmptyBorder(20, 0, 20, 0));
        descArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(welcomeLabel);
        leftPanel.add(subtitleLabel);
        leftPanel.add(descArea);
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

        // RIGHT PANEL - Form
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 40, 5, 40);
        gbc.weightx = 1.0;

        // "Sign up" Title
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel title = new JLabel("Sign Up", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(new EmptyBorder(0, 0, 10, 0));
        rightPanel.add(title, gbc);

        // Inputs
        nameField = new JTextField();
        nameField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Name"));
        gbc.gridy = 1;
        rightPanel.add(nameField, gbc);

        emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "E-mail"));
        gbc.gridy = 2;
        rightPanel.add(emailField, gbc);

        usernameField = new JTextField();
        usernameField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Username"));
        gbc.gridy = 3;
        rightPanel.add(usernameField, gbc);

        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Password"));
        gbc.gridy = 4;
        rightPanel.add(passwordField, gbc);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Confirm Password"));
        gbc.gridy = 5;
        rightPanel.add(confirmPasswordField, gbc);

        roleComboBox = new JComboBox<>(new String[]{"USER", "ADMIN"});
        roleComboBox.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.LIGHT_GRAY, 1), "Role"));
        gbc.gridy = 6;
        rightPanel.add(roleComboBox, gbc);

        // Register Button
        gbc.gridy = 7;
        gbc.insets = new Insets(20, 40, 10, 40);
        JButton registerBtn = new JButton("Sign Up");
        registerBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerBtn.setBackground(new Color(79, 70, 229));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setBorder(new EmptyBorder(10, 0, 10, 0));
        registerBtn.setFocusPainted(false);
        registerBtn.setOpaque(true);
        registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerBtn.addActionListener(this::handleRegister);
        rightPanel.add(registerBtn, gbc);

        // Login Link
        gbc.gridy = 8;
        gbc.insets = new Insets(10, 40, 10, 40);
        JLabel loginLbl = new JLabel("<html>Already have an account? <font color='#4f46e5'>Log in</font></html>", SwingConstants.CENTER);
        loginLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loginLbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginLbl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        rightPanel.add(loginLbl, gbc);

        mainPanel.add(rightPanel);
        add(mainPanel);
    }

    private void handleRegister(ActionEvent e) {
        String name = nameField.getText();
        String email = emailField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmPasswordField.getPassword());
        String role = (String) roleComboBox.getSelectedItem();

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            userController.register(name, email, username, password, role);
            JOptionPane.showMessageDialog(this, "Registration successful! You can now login.", "Success", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame().setVisible(true);
            this.dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Registration Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
