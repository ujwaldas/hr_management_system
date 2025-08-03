package com.hr.service;

import com.hr.dto.LoginRequest;
import com.hr.dto.LoginResponse;
import com.hr.dto.RegisterRequest;
import com.hr.entity.User;
import com.hr.exception.AuthenticationException;
import com.hr.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TokenService tokenService;
    
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public LoginResponse login(LoginRequest loginRequest) {
        try {
            // Find user by username or email
            User user = userRepository.findByUsernameOrEmail(loginRequest.getUsername(), loginRequest.getUsername())
                    .orElse(null);

            // Validate user exists
            if (user == null) {
                throw new AuthenticationException("Invalid username or password");
            }
            
            // Validate password
            if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                throw new AuthenticationException("Invalid username or password");
            }
            
            String token = UUID.randomUUID().toString();
            
            // Store token with user information
            tokenService.storeToken(token, user);
            
            Map<String, Object> response = Map.of(
                "id", user.getId().toString(),
                "username", user.getUsername(),
                "email", user.getEmail(),
                "role", user.getRole().toString()
            );
            return new LoginResponse(
                token,
                response
            );
            
        } catch (AuthenticationException e) {
            logger.error("🔴 AuthenticationException caught: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("🔴 Unexpected error: {}", e.getMessage(), e);
            throw new AuthenticationException("Authentication failed: " + e.getMessage());
        }
    }

    public Map<String, String> register(RegisterRequest registerRequest) {
        try {
            logger.info("=== REGISTRATION DEBUG START ===");
            logger.info("Registering user: {}", registerRequest.getUsername());
            logger.info("User email: {}", registerRequest.getEmail());
            logger.info("User role: {}", registerRequest.getRole());
            
            // Check if username already exists
            if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
                logger.warn("Username already exists: {}", registerRequest.getUsername());
                throw new AuthenticationException("Username already exists");
            }
            
            // Check if email already exists
            if (userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
                logger.warn("Email already exists: {}", registerRequest.getEmail());
                throw new AuthenticationException("Email already exists");
            }
            
            // Validate role
            User.Role role;
            try {
                role = User.Role.valueOf(registerRequest.getRole().toUpperCase());
                logger.info("Valid role: {}", role);
            } catch (IllegalArgumentException e) {
                logger.error("Invalid role provided: {}", registerRequest.getRole());
                throw new AuthenticationException("Invalid role. Must be ADMIN, HR, or EMPLOYEE");
            }
            
            // Create new user
            User newUser = new User();
            newUser.setUsername(registerRequest.getUsername());
            newUser.setEmail(registerRequest.getEmail());
            newUser.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
            newUser.setRole(role);
            
            logger.info("Created user object: {}", newUser.getUsername());
            
            // Save user to database
            User savedUser = userRepository.save(newUser);
            logger.info("✅ User saved successfully with ID: {}", savedUser.getId());
            logger.info("=== REGISTRATION DEBUG END ===");
            
            return Map.of(
                "message", "User registered successfully",
                "userId", savedUser.getId().toString(),
                "username", savedUser.getUsername(),
                "email", savedUser.getEmail(),
                "role", savedUser.getRole().toString()
            );
            
        } catch (AuthenticationException e) {
            logger.error("🔴 Registration AuthenticationException: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.error("🔴 Registration unexpected error: {}", e.getMessage(), e);
            throw new AuthenticationException("Registration failed: " + e.getMessage());
        }
    }
}