package com.delivery.confirmation.controller;

import com.delivery.confirmation.model.Order;
import com.delivery.confirmation.model.User;
import com.delivery.confirmation.repository.OrderRepository;
import com.delivery.confirmation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // Changed from RestController
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody; // Needed for JSON data

import java.util.HashMap;
import java.util.Map;
import java.util.List;

@Controller // This allows returning HTML files from src/main/resources/static
public class TestController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    // We add @ResponseBody here so this specific method still returns JSON data
    @GetMapping("/dashboard")
    @ResponseBody
    public Map<String, Object> getDashboardData() {
        Map<String, Object> data = new HashMap<>();
        List<User> users = userRepository.findAll();
        List<Order> orders = orderRepository.findAll();
        
        data.put("all_users", users);
        data.put("all_orders", orders);
        
        return data;
    }

    @GetMapping("/test-add")
    @ResponseBody
    public String addSampleUser() {
        User tempUser = new User(); 
        tempUser.setFullName("Tejas Technical");
        tempUser.setEmail("test_" + System.currentTimeMillis() + "@delivery.com"); 
        tempUser.setPhone("9876543210");
        tempUser.setPasswordHash("secure_pass_123");
        tempUser.setRole("ADMIN");
        tempUser.setIsActive(true);
        
        userRepository.save(tempUser);
        
        return "Successfully added user to MySQL! Check /dashboard now.";
    }

    // Now this will correctly look for src/main/resources/static/login.html
    @GetMapping("/login")
    public String showLoginPage() {
        return "login.html";
    }

    // Now this will correctly look for src/main/resources/static/home.html
    @GetMapping("/home")
    public String showHomePage() {
        return "home.html";
    }

    // Logic to handle the login form
    @GetMapping("/do-login")
    public String login(@RequestParam String email, @RequestParam String password) {
        return userRepository.findByEmail(email)
            .map(user -> {
                if (user.getPasswordHash().equals(password)) {
                    return "redirect:/home"; 
                } else {
                    return "redirect:/login?error=wrong_password";
                }
            })
            .orElse("redirect:/login?error=user_not_found");
    }
}