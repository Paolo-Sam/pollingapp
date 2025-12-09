package com.ty.pollingapp;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Find the User Entity from the database
    	// In UserDetailsServiceImpl.java, inside loadUserByUsername:

    	// Log the username Spring Security is looking for:
    	System.out.println("Attempting to load user: " + username);

    	User user = userRepository.findByUsername(username)
    	        .orElse(null);

    	if (user == null) {
    	    System.out.println("User NOT found in database.");
    	    throw new UsernameNotFoundException("User not found...");
    	}

    	// Log the found password and role from the database:
    	System.out.println("User FOUND. DB Password: " + user.getPassword());
    	System.out.println("User Role: " + user.getRole());

    	// ... rest of the method ...
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword()) // Spring Security will hash this internally
                .roles(user.getRole().replace("ROLE_", "")) // Use the roles field (e.g., "ADMIN" or "USER")
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}