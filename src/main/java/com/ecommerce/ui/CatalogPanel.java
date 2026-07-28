package com.ecommerce.ui;

import com.ecommerce.controller.ProductController;
import com.ecommerce.model.Product;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CatalogPanel extends JPanel {

    private final ProductController productController;
    private JTable productTable;
    private DefaultTableModel tableModel;

    public CatalogPanel() {
        this.productController = new ProductController();
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        initUI();
    }
    
    // Method to allow DashboardFrame to trigger refresh
    public void loadProducts() {
        if (tableModel == null) return;
        tableModel.setRowCount(0); // Clear existing data
        List<Product> products = productController.getAllProducts();
        
        for (Product p : products) {
            Object[] row = {
                p.getProductId(),
                p.getType(),
                p.getName(),
                p.getCategory(),
                String.format("$%.2f", p.getPrice()),
                String.format("$%.2f", p.calculateTax()),
                p.isAvailable() ? "Yes" : "No"
            };
            tableModel.addRow(row);
        }
    }

    private void initUI() {
        JLabel headerLbl = new JLabel("Product Catalog");
        headerLbl.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(headerLbl, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));

        String[] columnNames = {"ID", "Type", "Name", "Category", "Price", "Tax", "Availability"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);
        productTable.setRowHeight(30);
        productTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        productTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton refreshBtn = new JButton("Refresh Catalog");
        refreshBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshBtn.setBackground(new Color(41, 128, 185));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.addActionListener(e -> loadProducts());
        
        bottomPanel.add(refreshBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
