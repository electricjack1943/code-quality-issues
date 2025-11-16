package com.example;

import com.example.controller.UserController;
import com.example.service.UserService;
import com.example.model.User;

/**
 * Main application class demonstrating poor structure
 */
public class Application {
    
    public static void main(String[] args) {
        // Creating instances that will have circular dependencies
        UserController controller = new UserController();
        UserService service = new UserService();
        
        // Creating a user
        User user = new User();
        user.setId("1");
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setAge(25);
        
        // Demonstrating high complexity method
        String result = controller.processUserRequest(
            user.getId(), "create", "admin", "active", "IT", true, 5
        );
        System.out.println("Result: " + result);
        
        // This will trigger circular dependencies
        service.processUserRegistration(user);
    }
}

