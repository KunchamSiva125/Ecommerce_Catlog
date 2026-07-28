package com.ecommerce.ui;

import com.ecommerce.controller.ProductController;
import com.ecommerce.model.Product;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchPanel extends JPanel {

    private final ProductController productController;
    private JTextField searchField;
    private JTable productTable;
    private DefaultTableModel tableModel;

    public SearchPanel() {
        this.productController = new ProductController();
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        initUI();
    }

    private void initUI() {
        JLabel headerLbl = new JLabel("Search Products");
        headerLbl.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(headerLbl, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 20));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        topPanel.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        
        JLabel lbl = new JLabel("Keyword (Name or Category):");
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topPanel.add(lbl);
        
        searchField = new JTextField(25);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topPanel.add(searchField);
        
        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchBtn.setBackground(new Color(41, 128, 185));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(e -> performSearch());
        topPanel.add(searchBtn);

        centerPanel.add(topPanel, BorderLayout.NORTH);

        String[] columnNames = {"ID", "Type", "Name", "Category", "Price", "Details"};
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
        
        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
    }

    private void performSearch() {
        String keyword = searchField.getText();
        List<Product> results = productController.searchProducts(keyword);
        
        tableModel.setRowCount(0); // Clear previous results
        
        for (Product p : results) {
            Object[] row = {
                p.getProductId(),
                p.getType(),
                p.getName(),
                p.getCategory(),
                String.format("$%.2f", p.getPrice()),
                p.displayProductInfo() 
            };
            tableModel.addRow(row);
        }
        
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No products found for keyword: " + keyword, "Search Result", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
