package com.ecommerce.ui;

import com.ecommerce.controller.ProductController;
import com.ecommerce.exception.InvalidProductException;
import com.ecommerce.model.DigitalProduct;
import com.ecommerce.model.PhysicalProduct;
import com.ecommerce.model.Product;
import com.ecommerce.model.SubscriptionProduct;
import com.ecommerce.util.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class AddProductPanel extends JPanel {

    private final ProductController productController;

    private JComboBox<String> typeComboBox;
    private JTextField nameField;
    private JTextField priceField;
    private JTextField categoryField;
    private JTextField taxField;
    
    private String selectedImagePath = null;
    private JLabel imageLabel;

    // Specific fields
    private JTextField stockField;
    private JTextField weightField;
    private JTextField shippingField;
    private JTextField downloadLinkField;
    private JTextField licenseKeyField;
    private JTextField durationField;
    private JTextField billingCycleField;
    
    private JPanel specificFieldsPanel;

    public AddProductPanel() {
        this.productController = new ProductController();
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(40, 40, 40, 40));
        
        initUI();
    }

    private void initUI() {
        // Header
        JLabel headerLbl = new JLabel("Add New Product");
        headerLbl.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(headerLbl, BorderLayout.NORTH);

        // Form Container
        JPanel formContainer = new JPanel();
        formContainer.setLayout(new BoxLayout(formContainer, BoxLayout.Y_AXIS));
        formContainer.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.LIGHT_GRAY, 1, true),
            new EmptyBorder(30, 30, 30, 30)
        ));
        formContainer.setMaximumSize(new Dimension(600, 600));

        JPanel commonPanel = new JPanel(new GridLayout(0, 4, 10, 15));
        
        commonPanel.add(createLabel("Product Type:"));
        String[] types = {Constants.TYPE_PHYSICAL, Constants.TYPE_DIGITAL, Constants.TYPE_SUBSCRIPTION};
        typeComboBox = new JComboBox<>(types);
        typeComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        typeComboBox.addActionListener(e -> updateSpecificFields());
        commonPanel.add(typeComboBox);

        commonPanel.add(createLabel("Name:"));
        nameField = createTextField();
        commonPanel.add(nameField);

        commonPanel.add(createLabel("Category:"));
        categoryField = createTextField();
        commonPanel.add(categoryField);

        commonPanel.add(createLabel("Price:"));
        priceField = createTextField();
        commonPanel.add(priceField);
        
        commonPanel.add(createLabel("Product Image:"));
        JPanel imageUploadPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JButton uploadBtn = new JButton("Choose Image...");
        uploadBtn.addActionListener(e -> handleImageUpload());
        imageLabel = createLabel("No image selected");
        imageLabel.setBorder(new EmptyBorder(0, 10, 0, 0));
        imageUploadPanel.add(uploadBtn);
        imageUploadPanel.add(imageLabel);
        commonPanel.add(imageUploadPanel);

        commonPanel.add(createLabel("Tax (%):"));
        taxField = createTextField();
        commonPanel.add(taxField);
        
        formContainer.add(commonPanel);
        formContainer.add(Box.createRigidArea(new Dimension(0, 20)));

        specificFieldsPanel = new JPanel(new CardLayout());
        
        // Physical Panel
        JPanel physicalPanel = new JPanel(new GridLayout(0, 4, 10, 15));
        physicalPanel.add(createLabel("Stock:"));
        stockField = createTextField();
        physicalPanel.add(stockField);
        physicalPanel.add(createLabel("Weight (kg):"));
        weightField = createTextField();
        physicalPanel.add(weightField);
        physicalPanel.add(createLabel("Shipping Charge ($):"));
        shippingField = createTextField();
        physicalPanel.add(shippingField);
        physicalPanel.add(new JLabel("")); // Empty placeholder
        physicalPanel.add(new JLabel("")); // Empty placeholder
        specificFieldsPanel.add(physicalPanel, Constants.TYPE_PHYSICAL);

        // Digital Panel
        JPanel digitalPanel = new JPanel(new GridLayout(0, 4, 10, 15));
        digitalPanel.add(createLabel("Download Link:"));
        downloadLinkField = createTextField();
        digitalPanel.add(downloadLinkField);
        digitalPanel.add(createLabel("License Key:"));
        licenseKeyField = createTextField();
        digitalPanel.add(licenseKeyField);
        specificFieldsPanel.add(digitalPanel, Constants.TYPE_DIGITAL);

        // Subscription Panel
        JPanel subscriptionPanel = new JPanel(new GridLayout(0, 4, 10, 15));
        subscriptionPanel.add(createLabel("Duration (months):"));
        durationField = createTextField();
        subscriptionPanel.add(durationField);
        subscriptionPanel.add(createLabel("Billing Cycle:"));
        billingCycleField = createTextField();
        subscriptionPanel.add(billingCycleField);
        specificFieldsPanel.add(subscriptionPanel, Constants.TYPE_SUBSCRIPTION);

        formContainer.add(specificFieldsPanel);
        formContainer.add(Box.createRigidArea(new Dimension(0, 30)));

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton clearBtn = new JButton("Clear Form");
        clearBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        clearBtn.setFocusPainted(false);
        clearBtn.setForeground(Color.DARK_GRAY);
        clearBtn.addActionListener(e -> clearForm());
        
        JButton saveBtn = new JButton("Save Product");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setFocusPainted(false);
        saveBtn.setBackground(new Color(211, 47, 47));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.addActionListener(e -> handleSave());
        
        btnPanel.add(clearBtn);
        btnPanel.add(saveBtn);
        formContainer.add(btnPanel);

        // Wrap in another panel to prevent vertical stretching
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.add(formContainer);
        add(wrapper, BorderLayout.CENTER);
        
        updateSpecificFields();
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbl.setForeground(Color.DARK_GRAY);
        return lbl;
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return tf;
    }

    private void updateSpecificFields() {
        CardLayout cl = (CardLayout) (specificFieldsPanel.getLayout());
        cl.show(specificFieldsPanel, (String) typeComboBox.getSelectedItem());
    }

    private void handleImageUpload() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "png", "jpeg"));
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            
            try {
                File destDir = new File("src/main/resources/product_images");
                if (!destDir.exists()) destDir.mkdirs();
                
                String uniqueName = System.currentTimeMillis() + "_" + selectedFile.getName();
                File destFile = new File(destDir, uniqueName);
                
                Files.copy(selectedFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                selectedImagePath = destFile.getAbsolutePath();
                
                String displayName = selectedFile.getName();
                if (displayName.length() > 15) {
                    displayName = displayName.substring(0, 12) + "...";
                }
                imageLabel.setText(displayName);
                imageLabel.setToolTipText(selectedFile.getName());
                
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error copying image file", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleSave() {
        try {
            String type = (String) typeComboBox.getSelectedItem();
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            String category = categoryField.getText();
            double taxPercentage = Double.parseDouble(taxField.getText());

            Product product;

            if (Constants.TYPE_PHYSICAL.equals(type)) {
                int stock = Integer.parseInt(stockField.getText());
                double weight = Double.parseDouble(weightField.getText());
                double shipping = Double.parseDouble(shippingField.getText());
                product = new PhysicalProduct(0, name, price, category, selectedImagePath, taxPercentage, stock, weight, shipping);
            } else if (Constants.TYPE_DIGITAL.equals(type)) {
                String link = downloadLinkField.getText();
                String key = licenseKeyField.getText();
                product = new DigitalProduct(0, name, price, category, selectedImagePath, taxPercentage, link, key);
            } else {
                int duration = Integer.parseInt(durationField.getText());
                String cycle = billingCycleField.getText();
                product = new SubscriptionProduct(0, name, price, category, selectedImagePath, taxPercentage, duration, cycle);
            }

            productController.addProduct(product);
            JOptionPane.showMessageDialog(this, "Product added successfully!");
            clearForm();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format in numeric fields.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidProductException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            java.io.StringWriter sw = new java.io.StringWriter();
            ex.printStackTrace(new java.io.PrintWriter(sw));
            JOptionPane.showMessageDialog(this, "An unexpected error occurred:\n" + sw.toString(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearForm() {
        nameField.setText("");
        priceField.setText("");
        categoryField.setText("");
        taxField.setText("");
        stockField.setText("");
        weightField.setText("");
        shippingField.setText("");
        downloadLinkField.setText("");
        licenseKeyField.setText("");
        durationField.setText("");
        billingCycleField.setText("");
        selectedImagePath = null;
        imageLabel.setText("No image selected");
        imageLabel.setToolTipText(null);
    }
}
