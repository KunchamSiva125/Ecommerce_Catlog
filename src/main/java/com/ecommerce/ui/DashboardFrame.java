package com.ecommerce.ui;

import com.ecommerce.util.Constants;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Admin Dashboard styled like the Landing Page, integrating all tools.
 */
public class DashboardFrame extends JFrame {

    private JPanel centerCardPanel;
    private CardLayout cardLayout;
    
    private AddProductPanel addProductPanel;
    private UpdateProductPanel updateProductPanel;
    private DeleteProductPanel deleteProductPanel;
    private SearchPanel searchPanel;
    private CatalogPanel catalogPanel;

    public DashboardFrame() {
        setTitle(Constants.APP_TITLE + " - Admin Dashboard");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // TOP Navigation Bar
        JPanel navBar = createTopNavBar();
        mainPanel.add(navBar, BorderLayout.NORTH);

        // Content Area (Sidebar + Center Pane)
        JPanel contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(new Color(243, 244, 246));
        
        contentArea.add(createSidebar(), BorderLayout.WEST);

        // Center Card Pane
        cardLayout = new CardLayout();
        centerCardPanel = new JPanel(cardLayout);
        centerCardPanel.setBackground(new Color(243, 244, 246));
        centerCardPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Create Welcome Panel
        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBackground(new Color(243, 244, 246));
        
        JLabel welcomeMsg = new JLabel("Welcome to the Admin Dashboard", SwingConstants.CENTER);
        welcomeMsg.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeMsg.setForeground(new Color(100, 100, 100));
        
        JLabel descMsg = new JLabel("Select an option from the sidebar to manage products.", SwingConstants.CENTER);
        descMsg.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        descMsg.setForeground(Color.GRAY);
        
        JPanel msgPanel = new JPanel();
        msgPanel.setLayout(new BoxLayout(msgPanel, BoxLayout.Y_AXIS));
        msgPanel.setBackground(new Color(243, 244, 246));
        
        welcomeMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
        descMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
        descMsg.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        msgPanel.add(Box.createVerticalGlue());
        msgPanel.add(welcomeMsg);
        msgPanel.add(descMsg);
        msgPanel.add(Box.createVerticalGlue());
        
        welcomePanel.add(msgPanel, BorderLayout.CENTER);
        
        // Initialize Panels
        addProductPanel = new AddProductPanel();
        updateProductPanel = new UpdateProductPanel();
        deleteProductPanel = new DeleteProductPanel();
        searchPanel = new SearchPanel();
        catalogPanel = new CatalogPanel();
        
        // Add to CardLayout
        centerCardPanel.add(welcomePanel, "WELCOME");
        centerCardPanel.add(addProductPanel, "ADD_PRODUCT");
        centerCardPanel.add(updateProductPanel, "UPDATE_PRODUCT");
        centerCardPanel.add(deleteProductPanel, "DELETE_PRODUCT");
        centerCardPanel.add(searchPanel, "SEARCH_PRODUCT");
        centerCardPanel.add(catalogPanel, "CATALOG");
        
        contentArea.add(centerCardPanel, BorderLayout.CENTER);
        mainPanel.add(contentArea, BorderLayout.CENTER);
        
        add(mainPanel);
        cardLayout.show(centerCardPanel, "WELCOME");
    }

    private JPanel createTopNavBar() {
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(Color.WHITE);
        navBar.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(230, 230, 230), 1),
                new EmptyBorder(15, 50, 15, 50)
        ));
        
        JLabel logo = new JLabel("AppMart Admin");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logo.setForeground(new Color(79, 70, 229)); // Indigo
        logo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cardLayout.show(centerCardPanel, "WELCOME");
            }
        });
        navBar.add(logo, BorderLayout.WEST);
        
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        actionPanel.setBackground(Color.WHITE);

        JButton storeBtn = createBtn("Return to Store", false);
        storeBtn.addActionListener(e -> { 
            new LandingFrame(null).setVisible(true); 
            dispose(); 
        });
        
        JButton logoutBtn = createBtn("Logout", true);
        logoutBtn.addActionListener(e -> { 
            new LoginFrame().setVisible(true); 
            dispose(); 
        });

        actionPanel.add(storeBtn);
        actionPanel.add(logoutBtn);
        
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
        sidebar.setPreferredSize(new Dimension(250, 0));

        String[] options = {"Add Product", "Update Product", "Delete Product", "Search Product", "View Catalog"};
        String[] cards = {"ADD_PRODUCT", "UPDATE_PRODUCT", "DELETE_PRODUCT", "SEARCH_PRODUCT", "CATALOG"};
        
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
                    if (cardId.equals("CATALOG")) {
                        catalogPanel.loadProducts();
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
