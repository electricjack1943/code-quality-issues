package com.example.model;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Sample test to demonstrate code coverage
 * Note: Due to poor design (circular dependencies, hardcoded dependencies),
 * testing is intentionally difficult in this project.
 */
public class UserTest {
    
    @Test
    public void testUserCreation() {
        User user = new User();
        assertNotNull(user);
    }
    
    @Test
    public void testUserSettersAndGetters() {
        User user = new User();
        
        user.setId("1");
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setAge(25);
        
        assertEquals("1", user.getId());
        assertEquals("Test User", user.getName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals(25, user.getAge());
    }
    
    @Test
    public void testUserRoleAndStatus() {
        User user = new User();
        user.setRole("admin");
        user.setStatus("active");
        user.setDepartment("IT");
        
        assertEquals("admin", user.getRole());
        assertEquals("active", user.getStatus());
        assertEquals("IT", user.getDepartment());
    }
}

