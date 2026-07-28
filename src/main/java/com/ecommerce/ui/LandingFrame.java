package com.ecommerce.ui;

import com.ecommerce.controller.ProductController;
import com.ecommerce.model.Product;
import com.ecommerce.model.User;
import com.ecommerce.model.Order;
import com.ecommerce.service.OrderService;
import com.ecommerce.util.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.stream.Collectors;

public class LandingFrame extends JFrame {

    private User loggedInUser;
    private ProductController productController;
    private OrderService orderService;
    
    private JPanel centerCardPanel;
    private CardLayout cardLayout;
    
    private JPanel productsGridPanel;
    private JPanel ordersPanel;
    private JPanel profilePanel;
    private JPanel wishlistPanel;

    public LandingFrame() {
        this(null);
    }

    public LandingFrame(User user) {
        this.loggedInUser = user;
        this.productController = new ProductController();
        this.orderService = new OrderService();
        
        setTitle(Constants.APP_TITLE + " - Home");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        initUI();
        loadProducts("Home"); // Default view
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // TOP Navigation Bar
        JPanel navBar = createTopNavBar();
        mainPanel.add(navBar, BorderLayout.NORTH);

        // Content Area (Sidebar + Center Cards)
        JPanel contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(new Color(243, 244, 246)); // Soft SaaS gray
        
        if (loggedInUser != null) {
            JPanel sidebar = createSidebar();
            contentArea.add(sidebar, BorderLayout.WEST);
        }

        // Center Cards Setup
        cardLayout = new CardLayout();
        centerCardPanel = new JPanel(cardLayout);
        centerCardPanel.setBackground(new Color(243, 244, 246));
        centerCardPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        setupProductsView();
        setupOrdersView();
        setupProfileView();
        setupWishlistView();

        // Wrap productsGridPanel so it doesn't stretch vertically
        JPanel productsWrap = new JPanel(new BorderLayout());
        productsWrap.setBackground(new Color(243, 244, 246));
        productsWrap.add(productsGridPanel, BorderLayout.NORTH);

        centerCardPanel.add(new JScrollPane(productsWrap), "PRODUCTS");
        centerCardPanel.add(new JScrollPane(ordersPanel), "ORDERS");
        centerCardPanel.add(new JScrollPane(profilePanel), "PROFILE");
        centerCardPanel.add(new JScrollPane(wishlistPanel), "WISHLIST");

        contentArea.add(centerCardPanel, BorderLayout.CENTER);
        mainPanel.add(contentArea, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JPanel createTopNavBar() {
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(Color.WHITE);
        navBar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(230, 230, 230), 1),
                new EmptyBorder(15, 50, 15, 50)
        ));
        
        JLabel logo = new JLabel("AppMart");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logo.setForeground(new Color(79, 70, 229)); // Indigo
        navBar.add(logo, BorderLayout.WEST);
        
        JPanel linksPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        String[] links = {"Home", "Physical Products", "Digital Products", "Subscription Products"};
        for (String link : links) {
            JLabel lbl = new JLabel(link);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lbl.setForeground(Color.DARK_GRAY);
            lbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
            lbl.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    cardLayout.show(centerCardPanel, "PRODUCTS");
                    loadProducts(link);
                }
                @Override
                public void mouseEntered(MouseEvent e) { lbl.setForeground(new Color(79, 70, 229)); }
                @Override
                public void mouseExited(MouseEvent e) { lbl.setForeground(Color.DARK_GRAY); }
            });
            linksPanel.add(lbl);
        }
        linksPanel.setBackground(Color.WHITE);
        navBar.add(linksPanel, BorderLayout.CENTER);
        
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        actionPanel.setBackground(Color.WHITE);
        if (loggedInUser == null) {
            JButton loginBtn = createBtn("Login", true);
            loginBtn.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });
            JButton signinBtn = createBtn("Sign in", false);
            signinBtn.addActionListener(e -> { new RegisterFrame().setVisible(true); dispose(); });
            actionPanel.add(loginBtn);
            actionPanel.add(signinBtn);
        } else {
            JLabel welcomeLbl = new JLabel("Welcome, " + loggedInUser.getName());
            welcomeLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            actionPanel.add(welcomeLbl);

            if ("ADMIN".equalsIgnoreCase(loggedInUser.getRole())) {
                JButton adminBtn = createBtn("Dashboard", false);
                adminBtn.addActionListener(e -> { new DashboardFrame().setVisible(true); dispose(); });
                actionPanel.add(adminBtn);
            }

            JButton logoutBtn = createBtn("Logout", true);
            logoutBtn.addActionListener(e -> { new LandingFrame(null).setVisible(true); dispose(); });
            actionPanel.add(logoutBtn);
        }
        navBar.add(actionPanel, BorderLayout.EAST);
        return navBar;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Color.WHITE);
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(230, 230, 230), 1),
                new EmptyBorder(30, 20, 30, 20)
        ));
        sidebar.setPreferredSize(new Dimension(220, 0));

        String[] options = {"Products", "Wishlist", "Orders Placed", "Profile"};
        String[] cards = {"PRODUCTS", "WISHLIST", "ORDERS", "PROFILE"};
        
        for (int i = 0; i < options.length; i++) {
            String title = options[i];
            String cardId = cards[i];
            
            JLabel optLbl = new JLabel(title);
            optLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
            optLbl.setForeground(Color.DARK_GRAY);
            optLbl.setBorder(new EmptyBorder(15, 10, 15, 10));
            optLbl.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            optLbl.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if ("ORDERS".equals(cardId)) {
                        loadOrders();
                    } else if ("PROFILE".equals(cardId)) {
                        loadProfile();
                    } else if ("PRODUCTS".equals(cardId)) {
                        loadProducts("Home");
                    }
                    cardLayout.show(centerCardPanel, cardId);
                }
                @Override
                public void mouseEntered(MouseEvent e) { optLbl.setForeground(new Color(79, 70, 229)); }
                @Override
                public void mouseExited(MouseEvent e) { optLbl.setForeground(Color.DARK_GRAY); }
            });
            
            sidebar.add(optLbl);
            sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        return sidebar;
    }

    private void setupProductsView() {
        productsGridPanel = new JPanel(new GridLayout(0, 4, 25, 25));
        productsGridPanel.setBackground(new Color(243, 244, 246));
        productsGridPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
    }
    
    private void setupOrdersView() {
        ordersPanel = new JPanel();
        ordersPanel.setLayout(new BoxLayout(ordersPanel, BoxLayout.Y_AXIS));
        ordersPanel.setBackground(new Color(243, 244, 246));
        ordersPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
    }

    private void setupProfileView() {
        profilePanel = new JPanel(new BorderLayout());
        profilePanel.setBackground(new Color(243, 244, 246));
        profilePanel.setBorder(new EmptyBorder(20, 20, 20, 20));
    }
    
    private void setupWishlistView() {
        wishlistPanel = new JPanel(new BorderLayout());
        wishlistPanel.setBackground(new Color(243, 244, 246));
        JLabel msg = new JLabel("Wishlist feature coming soon...", SwingConstants.CENTER);
        msg.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        msg.setForeground(Color.GRAY);
        wishlistPanel.add(msg, BorderLayout.CENTER);
    }

    private void loadProducts(String filterType) {
        productsGridPanel.removeAll();
        List<Product> allProducts = productController.getAllProducts();
        List<Product> filteredList;

        if ("Physical Products".equals(filterType)) {
            filteredList = allProducts.stream().filter(p -> p instanceof com.ecommerce.model.PhysicalProduct).collect(Collectors.toList());
        } else if ("Digital Products".equals(filterType)) {
            filteredList = allProducts.stream().filter(p -> p instanceof com.ecommerce.model.DigitalProduct).collect(Collectors.toList());
        } else if ("Subscription Products".equals(filterType)) {
            filteredList = allProducts.stream().filter(p -> p instanceof com.ecommerce.model.SubscriptionProduct).collect(Collectors.toList());
        } else {
            filteredList = allProducts;
        }

        if (filteredList.isEmpty()) {
            JLabel emptyLabel = new JLabel("No products found in this category.");
            emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
            productsGridPanel.setLayout(new BorderLayout());
            productsGridPanel.add(emptyLabel, BorderLayout.CENTER);
        } else {
            productsGridPanel.setLayout(new GridLayout(0, 4, 25, 25));
            for (Product p : filteredList) {
                productsGridPanel.add(createProductCard(p));
            }
        }
        
        // Revalidate the parent wrapper as well
        productsGridPanel.getParent().revalidate();
        productsGridPanel.getParent().repaint();
    }
    
    private void loadOrders() {
        ordersPanel.removeAll();
        
        JLabel title = new JLabel("Orders Placed");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(new EmptyBorder(0, 0, 20, 0));
        ordersPanel.add(title);
        
        if (loggedInUser == null) return;
        
        List<Order> orders = orderService.getUserOrders(loggedInUser.getId());
        if (orders.isEmpty()) {
            ordersPanel.add(new JLabel("You have no past orders."));
        } else {
            for (Order o : orders) {
                JPanel card = new JPanel(new BorderLayout(20, 20));
                card.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(Color.LIGHT_GRAY, 1, true),
                    new EmptyBorder(15, 15, 15, 15)
                ));
                card.setMaximumSize(new Dimension(800, 80));
                
                JLabel name = new JLabel(o.getProductName());
                name.setFont(new Font("Segoe UI", Font.BOLD, 16));
                
                JLabel price = new JLabel(String.format("Total: $%.2f", o.getTotalPrice()));
                price.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                
                JPanel centerPanel = new JPanel(new GridLayout(2, 1));
                JLabel date = new JLabel("Ordered: " + o.getOrderDate().toString());
                date.setFont(new Font("Segoe UI", Font.ITALIC, 12));
                centerPanel.add(date);
                if (o.getDeliveryDate() != null) {
                    JLabel delivery = new JLabel("Est. Delivery: " + o.getDeliveryDate().toString());
                    delivery.setFont(new Font("Segoe UI", Font.ITALIC, 12));
                    delivery.setForeground(new Color(0, 102, 0));
                    centerPanel.add(delivery);
                }
                
                JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                rightPanel.add(price);
                
                JButton cancelBtn = createBtn("Cancel", false);
                cancelBtn.addActionListener(e -> {
                    int confirm = JOptionPane.showConfirmDialog(this, 
                        "Are you sure you want to cancel this order?", 
                        "Cancel Order", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        orderService.cancelOrder(o.getOrderId());
                        loadOrders();
                    }
                });
                rightPanel.add(cancelBtn);
                
                card.add(name, BorderLayout.WEST);
                card.add(centerPanel, BorderLayout.CENTER);
                card.add(rightPanel, BorderLayout.EAST);
                
                ordersPanel.add(card);
                ordersPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            }
        }
        ordersPanel.revalidate();
        ordersPanel.repaint();
    }
    
    private void loadProfile() {
        profilePanel.removeAll();
        if (loggedInUser == null) return;
        
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.LIGHT_GRAY, 1, true),
            new EmptyBorder(30, 30, 30, 30)
        ));
        
        JLabel title = new JLabel("My Profile");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        p.add(title);
        p.add(Box.createRigidArea(new Dimension(0, 20)));
        
        p.add(new JLabel("Name: " + loggedInUser.getName()));
        p.add(Box.createRigidArea(new Dimension(0, 10)));
        p.add(new JLabel("Email: " + loggedInUser.getEmail()));
        p.add(Box.createRigidArea(new Dimension(0, 10)));
        p.add(new JLabel("Role: " + loggedInUser.getRole()));
        
        profilePanel.add(p, BorderLayout.NORTH);
        profilePanel.revalidate();
        profilePanel.repaint();
    }

    private JPanel createProductCard(Product product) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(240, 360));
        card.setMaximumSize(new Dimension(240, 360));
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(0, 0, 20, 0) // Padding removed from top/sides to let image fill
        ));

        // Image Container (Light Gray Background)
        JPanel imageContainer = new JPanel(new GridBagLayout());
        imageContainer.setBackground(new Color(250, 250, 250));
        imageContainer.setPreferredSize(new Dimension(240, 180));
        imageContainer.setMaximumSize(new Dimension(240, 180));
        imageContainer.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel imageLbl = new JLabel();
        if (product.getImagePath() != null && !product.getImagePath().isEmpty() && new java.io.File(product.getImagePath()).exists()) {
            ImageIcon icon = new ImageIcon(product.getImagePath());
            Image img = icon.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
            imageLbl.setIcon(new ImageIcon(img));
        } else {
            imageLbl.setText("No Image");
            imageLbl.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            imageLbl.setForeground(Color.LIGHT_GRAY);
        }
        imageContainer.add(imageLbl);

        JLabel nameLbl = new JLabel(product.getName());
        nameLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        nameLbl.setForeground(Color.DARK_GRAY);
        nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel categoryLbl = new JLabel(product.getCategory());
        categoryLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        categoryLbl.setForeground(Color.GRAY);
        categoryLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        categoryLbl.setBorder(new EmptyBorder(5, 0, 10, 0));

        JLabel priceLbl = new JLabel(String.format("$%.2f", product.getPrice()));
        priceLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        priceLbl.setForeground(new Color(79, 70, 229));
        priceLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        priceLbl.setBorder(new EmptyBorder(10, 0, 15, 0));

        JButton buyBtn = createBtn("Buy Now", true);
        buyBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        buyBtn.addActionListener(e -> {
            if (loggedInUser == null) {
                JOptionPane.showMessageDialog(this, "Please log in to purchase products.", "Login Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            new CheckoutFrame(product, loggedInUser).setVisible(true);
        });

        card.add(imageContainer);
        card.add(Box.createVerticalStrut(15));
        card.add(nameLbl);
        card.add(categoryLbl);
        card.add(priceLbl);
        card.add(buyBtn);
        card.add(Box.createVerticalGlue());

        return card;
    }
    
    private JButton createBtn(String text, boolean isPrimary) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (isPrimary) {
            btn.setBackground(new Color(79, 70, 229)); // Indigo solid
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        } else {
            btn.setForeground(Color.DARK_GRAY);
            btn.setBackground(Color.WHITE);
            btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(9, 23, 9, 23)
            ));
        }
        return btn;
    }
}
