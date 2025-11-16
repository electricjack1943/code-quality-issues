package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * Configuration class demonstrating poor resource management and security issues
 */
public class DatabaseConfig {
    
    // Hardcoded credentials - SECURITY ISSUE
    private static final String DEFAULT_USER = "admin";
    private static final String DEFAULT_PASSWORD = "changeme123";
    
    // Singleton pattern but not thread-safe
    private static DatabaseConfig instance;
    private Connection connection;
    
    private DatabaseConfig() {
        // Private constructor
    }
    
    public static DatabaseConfig getInstance() {
        // Not thread-safe singleton
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }
    
    /**
     * Resource leak - connection never closed, file stream not closed
     */
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Reading config file but stream never closed
                FileInputStream fis = new FileInputStream("config.properties");
                Properties props = new Properties();
                props.load(fis);
                // FileInputStream never closed - resource leak
                
                String url = props.getProperty("db.url", "jdbc:mysql://localhost:3306/mydb");
                String user = props.getProperty("db.user", DEFAULT_USER);
                String password = props.getProperty("db.password", DEFAULT_PASSWORD);
                
                connection = DriverManager.getConnection(url, user, password);
            }
        } catch (Exception e) {
            // Exception swallowed
            try {
                // Fallback with hardcoded credentials
                connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mydb",
                    DEFAULT_USER,
                    DEFAULT_PASSWORD
                );
            } catch (Exception ex) {
                // Another swallowed exception
            }
        }
        return connection;
    }
    
    /**
     * Method that leaks multiple resources
     */
    public void loadConfiguration() {
        FileInputStream fis1 = null;
        FileInputStream fis2 = null;
        FileInputStream fis3 = null;
        
        try {
            fis1 = new FileInputStream("app.properties");
            fis2 = new FileInputStream("db.properties");
            fis3 = new FileInputStream("security.properties");
            
            // Process files but never close them
            // All three streams leak
        } catch (IOException e) {
            // Exception swallowed
        }
        // Resources never closed
    }
    
    /**
     * Hardcoded API keys - SECURITY ISSUE
     */
    public String getApiKey() {
        // Hardcoded API key - should be in environment variable or secure vault
        return "sk_live_51Hq3kL2Kj9mN8pQ7rT5vWxYzA4bC6dE9fG2hI5jK8lM1nO4pQ7rS0tU3vW6xY";
    }
    
    /**
     * Weak encryption key stored in code
     */
    public String getEncryptionKey() {
        // Weak, hardcoded encryption key
        return "MySecretKey123!";
    }
}

