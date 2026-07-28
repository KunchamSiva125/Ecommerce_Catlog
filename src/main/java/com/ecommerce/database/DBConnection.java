package com.ecommerce.database;

import com.ecommerce.util.Constants;
import com.ecommerce.exception.DatabaseException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton class for managing database connections.
 */
public class DBConnection {
    private static DBConnection instance;
    private Connection connection;

    private DBConnection() {
        try {
            // Load the MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(Constants.DB_URL, Constants.DB_USER, Constants.DB_PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new DatabaseException("Failed to establish database connection", e);
        }
    }

    public static DBConnection getInstance() {
        try {
            if (instance == null || instance.getConnection().isClosed()) {
                instance = new DBConnection();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check database connection status", e);
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
