# E-Commerce Product Catalog Application

## Project Overview
The E-Commerce Product Catalog is a robust, desktop-based application designed to manage and display various types of products in an e-commerce ecosystem. It provides an end-to-end solution for administrators to manage inventory and for users to browse, search, and checkout products. 

## Key Features
- **User Management**: Secure user registration and login functionality.
- **Product Management**: Full CRUD (Create, Read, Update, Delete) capabilities for managing the product catalog.
- **Polymorphic Product Types**: Support for diverse product categories, including:
  - *Physical Products* (Requires shipping, tracking weight and dimensions)
  - *Digital Products* (Requires download links and file sizes)
  - *Subscription Products* (Involves recurring billing and renewal periods)
- **Catalog & Search**: A rich and dynamic catalog view with advanced search and filtering mechanisms.
- **Order & Checkout**: Seamless checkout process mapping user sessions to orders.
- **Modern User Interface**: A sleek, responsive desktop UI styled with modern design principles (FlatLaf).

## Technology Stack
- **Language**: Java 17
- **UI Framework**: Java Swing integrated with **FlatLaf** for a modern, flat look-and-feel.
- **Architecture**: N-Tier Architecture (MVC pattern), cleanly separating concerns among:
  - UI (Presentation Layer)
  - Controllers (Request handling)
  - Services (Business Logic)
  - DAOs (Data Access Object / Persistence Layer)
- **Database**: MySQL (using JDBC for database connectivity)
- **Build Tool**: Apache Maven for dependency management and build automation.
- **Design Patterns Used**: Data Access Object (DAO), Model-View-Controller (MVC), and Inheritance/Polymorphism (for product models).

## Project Structure
- `ui`: Contains all graphical interfaces (e.g., Dashboard, Login, Catalog, Checkout).
- `controller` & `service`: Contains the core business logic and request routing.
- `dao` & `database`: Handles MySQL database connections and queries.
- `model`: Contains entity classes (`User`, `Order`, `Product`, `PhysicalProduct`, `DigitalProduct`, `SubscriptionProduct`).

## Potential Impact
This project demonstrates strong object-oriented programming (OOP) principles, a clear understanding of N-tier architecture, and practical experience with relational databases and modern Java desktop UI design.
