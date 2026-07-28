package com.ecommerce.ui;

import com.ecommerce.controller.ProductController;
import com.ecommerce.exception.ProductNotFoundException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class DeleteProductPanel extends JPanel {

    private final ProductController productController;
    private JTextField searchIdField;

    public DeleteProductPanel() {
        this.productController = new ProductController();
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        initUI();
    }

    private void initUI() {
        // Header
        JLabel headerLbl = new JLabel("Delete Product");
        headerLbl.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(headerLbl, BorderLayout.NORTH);

        JPanel centerWrap = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JPanel formContainer = new JPanel(new GridLayout(2, 2, 10, 20));
        formContainer.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.LIGHT_GRAY, 1, true),
                new EmptyBorder(30, 30, 30, 30)));

        JLabel lbl = new JLabel("Enter Product ID:");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        formContainer.add(lbl);

        searchIdField = new JTextField(10);
        searchIdField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        formContainer.add(searchIdField);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        clearBtn.addActionListener(e -> searchIdField.setText(""));
        formContainer.add(clearBtn);

        JButton deleteBtn = new JButton("Delete Product");
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        deleteBtn.setBackground(new Color(211, 47, 47));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(e -> handleDelete());
        formContainer.add(deleteBtn);

        centerWrap.add(formContainer);
        add(centerWrap, BorderLayout.CENTER);
    }

    private void handleDelete() {
        try {
            int id = Integer.parseInt(searchIdField.getText());

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete Product ID: " + id + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                productController.deleteProduct(id);
                JOptionPane.showMessageDialog(this, "Product deleted successfully!");
                searchIdField.setText("");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Product ID format", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ProductNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Not Found", JOptionPane.WARNING_MESSAGE);
        } catch (com.ecommerce.exception.InvalidProductException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
