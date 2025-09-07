package com.example.springbootmiddleware.config;

import com.example.springbootmiddleware.entity.Product;
import com.example.springbootmiddleware.entity.Role;
import com.example.springbootmiddleware.entity.User;
import com.example.springbootmiddleware.repository.ProductRepository;
import com.example.springbootmiddleware.repository.RoleRepository;
import com.example.springbootmiddleware.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collections;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if roles already exist
        if (roleRepository.count() == 0) {
            // Create roles
            Role adminRole = roleRepository.save(new Role("ADMIN"));
            Role userRole = roleRepository.save(new Role("USER"));
            
            // Create users
            User admin = new User("admin", passwordEncoder.encode("admin123"), null);
            User user = new User("user", passwordEncoder.encode("user123"), null);
            
            admin = userRepository.save(admin);
            user = userRepository.save(user);
            
            // Update users with roles
            admin.setRoles(Collections.singletonList(adminRole));
            user.setRoles(Collections.singletonList(userRole));
            
            userRepository.save(admin);
            userRepository.save(user);
        }
        
        // Create sample products if none exist
        if (productRepository.count() == 0) {
            Product product1 = new Product("Laptop", "High-performance laptop", 1200.00, 10);
            Product product2 = new Product("Smartphone", "Latest model smartphone", 800.00, 25);
            Product product3 = new Product("Headphones", "Noise-cancelling headphones", 200.00, 50);
            Product product4 = new Product("Tablet", "10-inch tablet with stylus", 400.00, 15);
            Product product5 = new Product("Smart Watch", "Fitness tracking smartwatch", 250.00, 30);
            
            productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5));
            
            System.out.println("Sample data initialized!");
        }
    }
}