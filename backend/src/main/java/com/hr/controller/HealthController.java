package com.hr.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "service", "HR Management System",
            "timestamp", System.currentTimeMillis()
        );
    }

    @GetMapping("/")
    public Map<String, String> root() {
        return Map.of("message", "HR Management System API is running");
    }
}