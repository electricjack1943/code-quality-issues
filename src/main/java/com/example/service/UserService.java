package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.controller.UserController;
import com.example.util.ValidationUtil;
import java.util.List;
import java.util.ArrayList;

/**
 * Service class demonstrating circular dependencies and poor separation of concerns
 */
public class UserService {
    
    // Circular dependency - Service depends on Controller
    private UserController userController;
    private UserRepository userRepository;
    
    public UserService() {
        this.userRepository = new UserRepository();
        // Circular dependency created
        this.userController = new UserController();
    }
    
    /**
     * High cyclomatic complexity with multiple nested conditions
     */
    public boolean validateUser(User user, String operation, String context, 
                                boolean requireEmail, boolean requirePhone,
                                int minAge, int maxAge, String country) {
        boolean isValid = false;
        
        if (user != null) {
            if (operation != null) {
                if (operation.equals("create")) {
                    if (user.getName() != null && !user.getName().isEmpty()) {
                        if (requireEmail) {
                            if (user.getEmail() != null && user.getEmail().contains("@")) {
                                if (requirePhone) {
                                    if (user.getPhone() != null && user.getPhone().length() > 9) {
                                        if (user.getAge() >= minAge) {
                                            if (user.getAge() <= maxAge) {
                                                if (country != null) {
                                                    if (country.equals("US") || country.equals("CA")) {
                                                        if (ValidationUtil.isValidEmail(user.getEmail())) {
                                                            isValid = true;
                                                        } else {
                                                            isValid = false;
                                                        }
                                                    } else if (country.equals("UK")) {
                                                        if (user.getPhone().startsWith("+44")) {
                                                            isValid = true;
                                                        } else {
                                                            isValid = false;
                                                        }
                                                    } else {
                                                        isValid = false;
                                                    }
                                                } else {
                                                    isValid = false;
                                                }
                                            } else {
                                                isValid = false;
                                            }
                                        } else {
                                            isValid = false;
                                        }
                                    } else {
                                        isValid = false;
                                    }
                                } else {
                                    if (user.getAge() >= minAge && user.getAge() <= maxAge) {
                                        isValid = true;
                                    } else {
                                        isValid = false;
                                    }
                                }
                            } else {
                                isValid = false;
                            }
                        } else {
                            if (user.getAge() >= minAge && user.getAge() <= maxAge) {
                                isValid = true;
                            } else {
                                isValid = false;
                            }
                        }
                    } else {
                        isValid = false;
                    }
                } else if (operation.equals("update")) {
                    // Similar nested structure
                    if (user.getId() != null) {
                        isValid = true;
                    } else {
                        isValid = false;
                    }
                } else {
                    isValid = false;
                }
            } else {
                isValid = false;
            }
        } else {
            isValid = false;
        }
        
        return isValid;
    }
    
    /**
     * Method that calls controller - creating circular dependency
     */
    public List<User> getUsersWithController() {
        // Circular dependency - service calling controller
        return userController.getAllUsers();
    }
    
    /**
     * Business logic mixed with data access
     */
    public void processUserRegistration(User user) {
        // Direct repository access in service (acceptable) but also calling controller
        if (userRepository.exists(user.getEmail())) {
            // Calling controller method creates circular dependency
            userController.processUserRequest(user.getId(), "update", "user", 
                                             "active", "IT", true, 1);
        } else {
            userRepository.save(user);
            // More controller calls
            userController.processUserRequest(user.getId(), "create", "user", 
                                             "active", "IT", true, 1);
        }
    }
    
    /**
     * Duplicate code - similar logic repeated
     */
    public boolean isUserEligible(User user) {
        if (user != null && user.getName() != null && !user.getName().isEmpty()) {
            if (user.getEmail() != null && user.getEmail().contains("@")) {
                if (user.getAge() >= 18 && user.getAge() <= 100) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean canUserVote(User user) {
        // Duplicate code - same logic as isUserEligible
        if (user != null && user.getName() != null && !user.getName().isEmpty()) {
            if (user.getEmail() != null && user.getEmail().contains("@")) {
                if (user.getAge() >= 18 && user.getAge() <= 100) {
                    return true;
                }
            }
        }
        return false;
    }
}

