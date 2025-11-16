package com.example.controller;

import com.example.service.UserService;
import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.util.SecurityUtil;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * This controller demonstrates poor layering - it directly accesses database,
 * contains business logic, and has high cyclomatic complexity.
 */
public class UserController {
    
    // Hardcoded database credentials - SECURITY ISSUE
    private static final String DB_URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "password123"; // Hardcoded password
    
    private UserService userService;
    private UserRepository userRepository;
    
    public UserController() {
        this.userService = new UserService();
        this.userRepository = new UserRepository();
    }
    
    /**
     * Method with excessive cyclomatic complexity
     * Multiple nested ifs, switches, and loops
     */
    public String processUserRequest(String userId, String action, String role, 
                                     String status, String department, 
                                     boolean isActive, int priority) {
        String result = "";
        
        // Nested conditionals creating high complexity
        if (userId != null && !userId.isEmpty()) {
            if (action != null) {
                switch (action) {
                    case "create":
                        if (role != null) {
                            if (role.equals("admin")) {
                                if (status != null) {
                                    if (status.equals("active")) {
                                        if (isActive) {
                                            if (priority > 0) {
                                                if (priority < 10) {
                                                    if (department != null) {
                                                        if (department.equals("IT") || department.equals("HR")) {
                                                            result = "User created successfully";
                                                        } else if (department.equals("Finance")) {
                                                            if (priority > 5) {
                                                                result = "User created with approval";
                                                            } else {
                                                                result = "User creation pending";
                                                            }
                                                        } else {
                                                            result = "Invalid department";
                                                        }
                                                    } else {
                                                        result = "Department required";
                                                    }
                                                } else {
                                                    result = "Priority too high";
                                                }
                                            } else {
                                                result = "Priority required";
                                            }
                                        } else {
                                            result = "User must be active";
                                        }
                                    } else if (status.equals("inactive")) {
                                        result = "Cannot create inactive user";
                                    } else {
                                        result = "Invalid status";
                                    }
                                } else {
                                    result = "Status required";
                                }
                            } else if (role.equals("user")) {
                                // More nested logic
                                if (status != null && status.equals("active")) {
                                    result = "Regular user created";
                                } else {
                                    result = "Invalid status for user";
                                }
                            } else if (role.equals("guest")) {
                                result = "Guest user created";
                            } else {
                                result = "Invalid role";
                            }
                        } else {
                            result = "Role required";
                        }
                        break;
                    case "update":
                        // Similar nested structure
                        if (role != null) {
                            if (status != null) {
                                result = "User updated";
                            } else {
                                result = "Status required for update";
                            }
                        } else {
                            result = "Role required for update";
                        }
                        break;
                    case "delete":
                        if (role != null && role.equals("admin")) {
                            result = "User deleted";
                        } else {
                            result = "Only admins can delete";
                        }
                        break;
                    default:
                        result = "Unknown action";
                }
            } else {
                result = "Action required";
            }
        } else {
            result = "User ID required";
        }
        
        return result;
    }
    
    /**
     * SQL Injection vulnerability - SECURITY ISSUE
     */
    public User getUserById(String userId) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        User user = null;
        
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            stmt = conn.createStatement();
            // SQL Injection vulnerability - user input directly concatenated
            String sql = "SELECT * FROM users WHERE id = '" + userId + "'";
            rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                user = new User();
                user.setId(rs.getString("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
            }
        } catch (Exception e) {
            // Empty catch block - code smell
        } finally {
            // Resource leak - connections not properly closed
            // Missing proper resource management
        }
        
        return user;
    }
    
    /**
     * Resource leak - file stream not closed
     */
    public String readConfigFile(String filename) {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(filename);
            byte[] data = new byte[1024];
            fis.read(data);
            return new String(data);
        } catch (IOException e) {
            return "";
        }
        // Resource leak - FileInputStream never closed
    }
    
    /**
     * Hardcoded encryption key - SECURITY ISSUE
     */
    public String encryptPassword(String password) {
        // Weak encryption with hardcoded key
        String key = "mySecretKey123"; // Hardcoded encryption key
        return SecurityUtil.encrypt(password, key);
    }
    
    /**
     * Direct database access in controller - POOR LAYERING
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getString("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                users.add(user);
            }
        } catch (Exception e) {
            // Swallowed exception
        }
        // Connection leak - never closed
        return users;
    }
}

