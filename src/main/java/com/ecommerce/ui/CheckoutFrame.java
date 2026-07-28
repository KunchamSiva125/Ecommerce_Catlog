package com.ecommerce.ui;

import com.ecommerce.model.Product;
import com.ecommerce.model.User;
import com.ecommerce.model.Order;
import com.ecommerce.service.OrderService;
import com.ecommerce.util.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;

public class CheckoutFrame extends JFrame {
    private final Product product;
    private final User user;
    private final OrderService orderService;

    public CheckoutFrame(Product product, User user) {
        this.product = product;
        this.user = user;
        this.orderService = new OrderService();

        setTitle(Constants.APP_TITLE + " - Checkout");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Header
        JLabel headerLbl = new JLabel("Checkout");
        headerLbl.setFont(new Font("Segoe UI", Font.BOLD, 22));
        mainPanel.add(headerLbl, BorderLayout.NORTH);

        // Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        
        // Image thumbnail
        if (product.getImagePath() != null && !product.getImagePath().isEmpty() && new java.io.File(product.getImagePath()).exists()) {
            JLabel imgLbl = new JLabel();
            ImageIcon icon = new ImageIcon(product.getImagePath());
            Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            imgLbl.setIcon(new ImageIcon(img));
            imgLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
            imgLbl.setBorder(new EmptyBorder(0, 0, 15, 0));
            detailsPanel.add(imgLbl);
        }

        double basePrice = product.getPrice();
        double tax = product.calculateTax(); 
        double total = basePrice + tax;

        addDetailRow(detailsPanel, "Product:", product.getName());
        addDetailRow(detailsPanel, "Category:", product.getCategory());
        detailsPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        addDetailRow(detailsPanel, "Base Price:", String.format("$%.2f", basePrice));
        addDetailRow(detailsPanel, String.format("Tax (%.1f%%):", product.getTaxPercentage()), String.format("$%.2f", tax));
        
        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        detailsPanel.add(sep);
        
        addDetailRow(detailsPanel, "Total:", String.format("$%.2f", total));

        mainPanel.add(detailsPanel, BorderLayout.CENTER);

        // Footer / Button
        JButton placeOrderBtn = new JButton("Place Order");
        placeOrderBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        placeOrderBtn.setBackground(new Color(211, 47, 47));
        placeOrderBtn.setForeground(Color.WHITE);
        placeOrderBtn.setFocusPainted(false);
        placeOrderBtn.setBorder(new EmptyBorder(10, 20, 10, 20));
        placeOrderBtn.addActionListener(e -> {
            Order order = new Order();
            order.setUserId(user.getId());
            order.setProductId(product.getProductId());
            order.setProductName(product.getName());
            order.setTotalPrice(total);
            
            orderService.placeOrder(order);
            
            String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
            JOptionPane.showMessageDialog(this, 
                "Order placed successfully!\nDate: " + time, 
                "Success", JOptionPane.INFORMATION_MESSAGE);
                
            this.dispose();
        });

        mainPanel.add(placeOrderBtn, BorderLayout.SOUTH);
        add(mainPanel);
    }

    private void addDetailRow(JPanel parent, String label, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        row.add(lbl, BorderLayout.WEST);
        row.add(val, BorderLayout.EAST);
        parent.add(row);
    }
}
