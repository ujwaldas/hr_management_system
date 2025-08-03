package com.hr.controller;

import com.hr.dto.LoginRequest;
import com.hr.dto.LoginResponse;
import com.hr.dto.RegisterRequest;
import com.hr.exception.AuthenticationException;
import com.hr.service.AuthService;
import com.hr.service.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication management APIs")
@CrossOrigin(origins = "*")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthService authService;
    
    @Autowired
    private TokenService tokenService;
    
    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate user and return JWT token")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        logger.info("=== LOGIN API CALL ===");
        logger.info("Request received for username: {}", loginRequest.getUsername());
        
        try {
            LoginResponse response = authService.login(loginRequest);
            return ResponseEntity.ok(response);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "An unexpected error occurred"));
        }
    }

    @PostMapping("/register")
    @Operation(summary = "User registration", description = "Register a new user")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        logger.info("=== REGISTRATION API CALL ===");
        logger.info("Registration request for username: {}", registerRequest.getUsername());
        
        try {
            Map<String, String> response = authService.register(registerRequest);
            logger.info("✅ Registration successful for user: {}", registerRequest.getUsername());
            return ResponseEntity.ok(response);
        } catch (AuthenticationException e) {
            logger.warn("❌ Registration failed for user: {}, Error: {}", registerRequest.getUsername(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            logger.error("🔴 Unexpected error during registration for user: {}", registerRequest.getUsername(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "An unexpected error occurred"));
        }
    }

    @PostMapping("/logout")
    @Operation(summary = "User logout", description = "Logout user and invalidate token")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String authHeader) {
        logger.info("=== LOGOUT API CALL ===");
        
        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                tokenService.removeToken(token);
                logger.info("✅ Logout successful");
                return ResponseEntity.ok(Map.of("message", "Logout successful"));
            }
            return ResponseEntity.ok(Map.of("message", "No token provided"));
        } catch (Exception e) {
            logger.error("🔴 Error during logout", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Logout failed"));
        }
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user", description = "Get current authenticated user information")
    public ResponseEntity<?> getCurrentUser() {
        logger.info("=== GET CURRENT USER API CALL ===");
        // Mock response for now
        return ResponseEntity.ok(Map.of(
            "id", "123e4567-e89b-12d3-a456-426614174000",
            "username", "admin",
            "email", "admin@hr.com",
            "role", "ADMIN"
        ));
    }

    @GetMapping("/test-debug")
    public ResponseEntity<?> testDebug() {
        logger.info("=== TEST DEBUG ENDPOINT ===");
        logger.info("Time: {}", new java.util.Date());
        logger.info("This should appear in logs");
        
        return ResponseEntity.ok(Map.of(
            "message", "Check logs for debug output",
            "timestamp", new java.util.Date().toString()
        ));
    }
}