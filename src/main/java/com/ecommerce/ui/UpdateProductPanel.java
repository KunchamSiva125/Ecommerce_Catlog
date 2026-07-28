package com.ecommerce.ui;

import com.ecommerce.controller.ProductController;
import com.ecommerce.exception.InvalidProductException;
import com.ecommerce.exception.ProductNotFoundException;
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

public class UpdateProductPanel extends JPanel {

    private final ProductController productController;
    private Product currentProduct;

    private JTextField searchIdField;
    
    private JTextField nameField;
    private JTextField priceField;
    private JTextField categoryField;
    private JTextField taxField;
    private JLabel typeLabel;
    
    private String selectedImagePath = null;
    private JLabel imageLabel;

    private JTextField stockField;
    private JTextField weightField;
    private JTextField shippingField;
    private JTextField downloadLinkField;
    private JTextField licenseKeyField;
    private JTextField durationField;
    private JTextField billingCycleField;
    
    private JPanel specificFieldsPanel;
    private JPanel mainContentPanel;

    public UpdateProductPanel() {
        this.productController = new ProductController();
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(40, 40, 40, 40));
        
        initUI();
    }

    private void initUI() {
        // Header
        JLabel headerLbl = new JLabel("Update Product");
        headerLbl.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(headerLbl, BorderLayout.NORTH);

        JPanel contentWrapper = new JPanel();
        contentWrapper.setLayout(new BoxLayout(contentWrapper, BoxLayout.Y_AXIS));

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.LIGHT_GRAY, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        searchPanel.setMaximumSize(new Dimension(800, 80));
        
        searchPanel.add(createLabel("Product ID:"));
        searchIdField = new JTextField(15);
        searchIdField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchPanel.add(searchIdField);
        
        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchBtn.setBackground(new Color(41, 128, 185)); // Blueish for search
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(e -> handleSearch());
        searchPanel.add(searchBtn);
        
        contentWrapper.add(searchPanel);
        contentWrapper.add(Box.createRigidArea(new Dimension(0, 20)));

        // Form Container
        mainContentPanel = new JPanel();
        mainContentPanel.setLayout(new BoxLayout(mainContentPanel, BoxLayout.Y_AXIS));
        mainContentPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.LIGHT_GRAY, 1, true),
            new EmptyBorder(30, 30, 30, 30)
        ));
        mainContentPanel.setMaximumSize(new Dimension(800, 600));
        mainContentPanel.setVisible(false); // hidden initially

        JPanel commonPanel = new JPanel(new GridLayout(0, 4, 10, 15));
        
        commonPanel.add(createLabel("Product Type:"));
        typeLabel = new JLabel();
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        commonPanel.add(typeLabel);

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
        
        mainContentPanel.add(commonPanel);
        mainContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));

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

        mainContentPanel.add(specificFieldsPanel);
        mainContentPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setForeground(Color.DARK_GRAY);
        cancelBtn.addActionListener(e -> mainContentPanel.setVisible(false));
        
        JButton updateBtn = new JButton("Update Product");
        updateBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        updateBtn.setBackground(new Color(211, 47, 47));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.addActionListener(e -> handleUpdate());
        
        btnPanel.add(cancelBtn);
        btnPanel.add(updateBtn);
        mainContentPanel.add(btnPanel);

        contentWrapper.add(mainContentPanel);
        
        JPanel outerWrap = new JPanel(new FlowLayout(FlowLayout.LEFT));
        outerWrap.add(contentWrapper);
        
        add(outerWrap, BorderLayout.CENTER);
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

    private void handleSearch() {
        try {
            int id = Integer.parseInt(searchIdField.getText());
            currentProduct = productController.getProductById(id);
            
            populateFields();
            mainContentPanel.setVisible(true);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Product ID format", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ProductNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Not Found", JOptionPane.WARNING_MESSAGE);
            mainContentPanel.setVisible(false);
        } catch (InvalidProductException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateFields() {
        typeLabel.setText(currentProduct.getType());
        nameField.setText(currentProduct.getName());
        priceField.setText(String.valueOf(currentProduct.getPrice()));
        categoryField.setText(currentProduct.getCategory());
        taxField.setText(String.valueOf(currentProduct.getTaxPercentage()));
        
        selectedImagePath = currentProduct.getImagePath();
        if (selectedImagePath != null && !selectedImagePath.isEmpty()) {
            File imgFile = new File(selectedImagePath);
            String displayName = imgFile.getName();
            if (displayName.length() > 15) {
                displayName = displayName.substring(0, 12) + "...";
            }
            imageLabel.setText(displayName);
            imageLabel.setToolTipText(imgFile.getName());
        } else {
            imageLabel.setText("No image selected");
            imageLabel.setToolTipText(null);
        }

        CardLayout cl = (CardLayout) (specificFieldsPanel.getLayout());
        cl.show(specificFieldsPanel, currentProduct.getType());

        if (currentProduct instanceof PhysicalProduct) {
            PhysicalProduct p = (PhysicalProduct) currentProduct;
            stockField.setText(String.valueOf(p.getStock()));
            weightField.setText(String.valueOf(p.getWeight()));
            shippingField.setText(String.valueOf(p.getShippingCharge()));
        } else if (currentProduct instanceof DigitalProduct) {
            DigitalProduct d = (DigitalProduct) currentProduct;
            downloadLinkField.setText(d.getDownloadLink());
            licenseKeyField.setText(d.getLicenseKey());
        } else if (currentProduct instanceof SubscriptionProduct) {
            SubscriptionProduct s = (SubscriptionProduct) currentProduct;
            durationField.setText(String.valueOf(s.getDuration()));
            billingCycleField.setText(s.getBillingCycle());
        }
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

    private void handleUpdate() {
        if (currentProduct == null) return;

        try {
            currentProduct.setName(nameField.getText());
            currentProduct.setPrice(Double.parseDouble(priceField.getText()));
            currentProduct.setCategory(categoryField.getText());
            currentProduct.setTaxPercentage(Double.parseDouble(taxField.getText()));
            currentProduct.setImagePath(selectedImagePath);

            if (currentProduct instanceof PhysicalProduct) {
                PhysicalProduct p = (PhysicalProduct) currentProduct;
                p.setStock(Integer.parseInt(stockField.getText()));
                p.setWeight(Double.parseDouble(weightField.getText()));
                p.setShippingCharge(Double.parseDouble(shippingField.getText()));
            } else if (currentProduct instanceof DigitalProduct) {
                DigitalProduct d = (DigitalProduct) currentProduct;
                d.setDownloadLink(downloadLinkField.getText());
                d.setLicenseKey(licenseKeyField.getText());
            } else if (currentProduct instanceof SubscriptionProduct) {
                SubscriptionProduct s = (SubscriptionProduct) currentProduct;
                s.setDuration(Integer.parseInt(durationField.getText()));
                s.setBillingCycle(billingCycleField.getText());
            }

            productController.updateProduct(currentProduct);
            JOptionPane.showMessageDialog(this, "Product updated successfully!");
            mainContentPanel.setVisible(false);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format in numeric fields.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidProductException | ProductNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
