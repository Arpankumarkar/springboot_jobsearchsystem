package com.jss.authservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.jss.authservice.model.User;
import com.jss.authservice.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User register(User u) {
        try {
            System.out.println("Attempting to register user: " + u.getUsername());
            u.setPassword(encoder.encode(u.getPassword()));
            User savedUser = repo.save(u);
            System.out.println("User saved successfully with ID: " + savedUser.getId());
            return savedUser;
        } catch (Exception e) {
            System.err.println("Error while saving user: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public User findByUsername(String username) {
        return repo.findByUsername(username).orElse(null);
    }
}
