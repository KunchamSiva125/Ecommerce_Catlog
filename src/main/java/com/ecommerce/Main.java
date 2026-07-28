package com.ecommerce;

import com.formdev.flatlaf.themes.FlatMacLightLaf;
import com.ecommerce.ui.LoginFrame;

import javax.swing.*;

/**
 * Main application entry point.
 */
public class Main {
    public static void main(String[] args) {
        // Set global styling properties for a neat, modern look
        UIManager.put("defaultFont", new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        UIManager.put("Button.arc", 12);
        UIManager.put("Component.arc", 12);
        UIManager.put("TextComponent.arc", 12);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new java.awt.Insets(2, 2, 2, 2));
        UIManager.put("Component.focusWidth", 2);
        UIManager.put("Button.innerFocusWidth", 2);

        // Premium Indigo accent color
        UIManager.put("Component.focusColor", new java.awt.Color(79, 70, 229, 100));
        UIManager.put("Component.focusedBorderColor", new java.awt.Color(79, 70, 229));
        UIManager.put("Button.default.background", new java.awt.Color(79, 70, 229));
        UIManager.put("Button.default.hoverBackground", new java.awt.Color(67, 56, 202));
        UIManager.put("Button.default.foreground", java.awt.Color.WHITE);

        // Set FlatLaf macOS style for premium look
        try {
            UIManager.setLookAndFeel(new FlatMacLightLaf());
        } catch (Exception e) {
            System.err.println("Failed to set FlatLaf Look and Feel: " + e.getMessage());
        }

        // Run UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            com.ecommerce.ui.LandingFrame landingFrame = new com.ecommerce.ui.LandingFrame();
            landingFrame.setVisible(true);
        });
    }
}
