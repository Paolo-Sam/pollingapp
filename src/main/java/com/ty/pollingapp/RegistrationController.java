package com.ty.pollingapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class RegistrationController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // GET mapping to display the sign-up page
    @GetMapping("/register")
    public String showRegistrationForm() {
        // This returns the template file name (src/main/resources/templates/signup.html)
        return "signup"; 
    }

    // POST mapping to process the registration submission
    @PostMapping("/register")
    @ResponseBody // Important: Since this is an API endpoint, return JSON/String, not a view
    public ResponseEntity<String> registerUser(@RequestBody User registrationRequest) {
        
        // 1. Basic Validation
        if (registrationRequest.getUsername() == null || registrationRequest.getUsername().isEmpty() ||
            registrationRequest.getPassword() == null || registrationRequest.getPassword().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username and password are required.");
        }

        // 2. Check if user already exists
        if (userRepository.findByUsername(registrationRequest.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username is already taken.");
        }

        // 3. Create new user entity
        User newUser = new User();
        newUser.setUsername(registrationRequest.getUsername());
        
        // Hash the password before saving!
        newUser.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));
        
        // Assign the default role for new users
        newUser.setRole("ROLE_USER"); 
        
        try {
            userRepository.save(newUser);
            return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully!");
        } catch (Exception e) {
            // Catch any unexpected DB errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Could not register user due to a server error.");
        }
        
    }
}