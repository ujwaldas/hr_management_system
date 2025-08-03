package com.hr.controller;

import com.hr.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Dashboard & Reports", description = "Dashboard statistics and reports APIs")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    private static final Logger logger = LoggerFactory.getLogger(DashboardController.class);
    
    @Autowired
    private DashboardService dashboardService;
    
    @GetMapping("/dashboard")
    @Operation(summary = "Get dashboard statistics", description = "Retrieve dashboard statistics including employee count, salary, leaves, and attendance")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        logger.info("=== DASHBOARD STATS API CALL ===");
        
        try {
            Map<String, Object> stats = dashboardService.getDashboardStats();
            logger.info("✅ Dashboard stats retrieved successfully");
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            logger.error("🔴 Error retrieving dashboard stats: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body(Map.of("error", "Failed to retrieve dashboard statistics"));
        }
    }
    
    @GetMapping("/recent-activities")
    @Operation(summary = "Get recent activities", description = "Retrieve recent activities for the dashboard")
    public ResponseEntity<List<Map<String, Object>>> getRecentActivities() {
        logger.info("=== RECENT ACTIVITIES API CALL ===");
        
        try {
            List<Map<String, Object>> activities = dashboardService.getRecentActivities();
            logger.info("✅ Recent activities retrieved successfully");
            return ResponseEntity.ok(activities);
        } catch (Exception e) {
            logger.error("🔴 Error retrieving recent activities: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError()
                .body(List.of(Map.of("error", "Failed to retrieve recent activities")));
        }
    }
} 