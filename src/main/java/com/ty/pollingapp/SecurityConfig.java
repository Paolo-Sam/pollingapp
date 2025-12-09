package com.ty.pollingapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
		
		@Autowired
		private UserDetailsServiceImpl userDetailsService;


	    // Configure Authentication Manager to use your service and encoder
	   
	 // In src/main/java/com/example/pollingapp/config/SecurityConfig.java

		
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for API development
            .authorizeHttpRequests(auth -> auth
            	    // 1. PUBLIC ACCESS (must be at the top)
            	    .requestMatchers("/login", "/register").permitAll()
            	    .requestMatchers(HttpMethod.POST, "/register").permitAll()
            	    
            	    // Allow static files needed by login/signup pages
            	    .requestMatchers("/css/**", "/js/**").permitAll() 
            	
            	    // 2. PROTECTED ACCESS
            	    // ADMIN access only: Total votes
            	    .requestMatchers("/api/polls/admin/**").hasRole("ADMIN")
            	    
            	    // USER access only: Voting endpoint
            	    .requestMatchers("/api/polls/{id}/vote/**").hasRole("USER")
            	    
            	    // Any other request requires authentication
            	    .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login") 
                .permitAll()
                .defaultSuccessUrl("/user_vote.html", true) 
                .permitAll()
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }

    // Bean for password hashing
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); 
    }
}