package com.ty.pollingapp;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class AdminPasswordHashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String adminPassword = "adminpass"; // Example: "superadmin"
        
        String hashedPassword = encoder.encode(adminPassword);
        
        System.out.println("--- Generated Admin Hash ---");
        System.out.println("Username: admin");
        System.out.println("Password (Plain): " + adminPassword);
        System.out.println("Hashed Password: " + hashedPassword);
        System.out.println("----------------------------");
    }
}