package com.example.repository;

import com.example.model.User;
import com.example.service.UserService;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class demonstrating circular dependencies and poor resource management
 */
public class UserRepository {
    
    // Circular dependency - Repository depends on Service
    private UserService userService;
    
    // Hardcoded configuration - should be externalized
    private static final String DB_URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root123"; // Another hardcoded password
    
    public UserRepository() {
        // Circular dependency
        this.userService = new UserService();
    }
    
    /**
     * SQL Injection vulnerability with string concatenation
     */
    public User findByEmail(String email) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            stmt = conn.createStatement();
            // SQL Injection - direct string concatenation
            String sql = "SELECT * FROM users WHERE email = '" + email + "'";
            rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getString("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                return user;
            }
        } catch (Exception e) {
            // Empty catch block - exception swallowed
        } finally {
            // Resource leak - connections not closed
        }
        
        return null;
    }
    
    /**
     * Multiple resource leaks
     */
    public void save(User user) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            // Using PreparedStatement but still vulnerable due to string building
            String sql = "INSERT INTO users (id, name, email) VALUES ('" + 
                        user.getId() + "', '" + user.getName() + "', '" + 
                        user.getEmail() + "')";
            pstmt = conn.prepareStatement(sql);
            pstmt.executeUpdate();
            
            // Calling service method - circular dependency
            userService.processUserRegistration(user);
        } catch (Exception e) {
            // Exception swallowed
        }
        // Resources never closed - connection leak
    }
    
    /**
     * Method with high cyclomatic complexity
     */
    public List<User> findUsers(String name, String email, String role, 
                                String status, int minAge, int maxAge,
                                boolean activeOnly, String department) {
        List<User> users = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            stmt = conn.createStatement();
            
            // Building SQL with multiple conditions - high complexity
            StringBuilder sql = new StringBuilder("SELECT * FROM users WHERE 1=1");
            
            if (name != null && !name.isEmpty()) {
                sql.append(" AND name = '").append(name).append("'");
            }
            if (email != null && !email.isEmpty()) {
                sql.append(" AND email = '").append(email).append("'");
            }
            if (role != null) {
                if (role.equals("admin")) {
                    sql.append(" AND role = 'admin'");
                } else if (role.equals("user")) {
                    sql.append(" AND role = 'user'");
                } else if (role.equals("guest")) {
                    sql.append(" AND role = 'guest'");
                }
            }
            if (status != null) {
                if (status.equals("active")) {
                    sql.append(" AND status = 'active'");
                } else if (status.equals("inactive")) {
                    sql.append(" AND status = 'inactive'");
                } else if (status.equals("pending")) {
                    sql.append(" AND status = 'pending'");
                }
            }
            if (minAge > 0) {
                sql.append(" AND age >= ").append(minAge);
            }
            if (maxAge > 0) {
                sql.append(" AND age <= ").append(maxAge);
            }
            if (activeOnly) {
                sql.append(" AND active = 1");
            }
            if (department != null) {
                if (department.equals("IT")) {
                    sql.append(" AND department = 'IT'");
                } else if (department.equals("HR")) {
                    sql.append(" AND department = 'HR'");
                } else if (department.equals("Finance")) {
                    sql.append(" AND department = 'Finance'");
                }
            }
            
            // SQL Injection vulnerability - user input in SQL
            rs = stmt.executeQuery(sql.toString());
            
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getString("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                users.add(user);
            }
        } catch (Exception e) {
            // Exception swallowed
        }
        // Multiple resource leaks
        return users;
    }
    
    /**
     * Exists method that creates circular dependency
     */
    public boolean exists(String email) {
        User user = findByEmail(email);
        if (user != null) {
            // Calling service - circular dependency
            return userService.validateUser(user, "create", "registration", 
                                          true, false, 18, 100, "US");
        }
        return false;
    }
}

