package com.hr.service;

import com.hr.entity.Employee;
import com.hr.entity.Leave;
import com.hr.entity.Attendance;
import com.hr.repository.EmployeeRepository;
import com.hr.repository.LeaveRepository;
import com.hr.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private LeaveRepository leaveRepository;
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Employee statistics
        stats.put("totalEmployees", employeeRepository.count());
        stats.put("activeEmployees", employeeRepository.countByIsActive(true));
        
        // Salary statistics
        BigDecimal totalSalary = employeeRepository.getTotalSalary();
        stats.put("totalSalary", totalSalary != null ? totalSalary.doubleValue() : 0.0);
        
        // Leave statistics
        stats.put("pendingLeaves", leaveRepository.countByStatus(Leave.LeaveStatus.PENDING));
        stats.put("approvedLeaves", leaveRepository.countByStatus(Leave.LeaveStatus.APPROVED));
        
        // Attendance statistics
        LocalDate today = LocalDate.now();
        LocalDate startOfMonth = today.withDayOfMonth(1);
        long totalWorkDays = today.getDayOfMonth(); // Simplified calculation
        long attendanceCount = attendanceRepository.countAttendanceInPeriod(startOfMonth, today);
        
        double attendanceRate = totalWorkDays > 0 ? (double) attendanceCount / totalWorkDays * 100 : 0.0;
        stats.put("attendanceRate", Math.round(attendanceRate * 100.0) / 100.0);
        
        return stats;
    }
    
    public List<Map<String, Object>> getRecentActivities() {
        // Get recent activities (last 10 records)
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
        
        List<Map<String, Object>> activities = new ArrayList<>();
        
        // Recent employees
        List<Employee> recentEmployees = employeeRepository.findRecentEmployees(thirtyDaysAgo);
        for (Employee emp : recentEmployees) {
            Map<String, Object> activity = new HashMap<>();
            activity.put("type", "NEW_EMPLOYEE");
            activity.put("message", "New employee " + emp.getFirstName() + " " + emp.getLastName() + " joined");
            activity.put("timestamp", emp.getCreatedAt());
            activities.add(activity);
        }
        
        // Recent leaves
        List<Leave> recentLeaves = leaveRepository.findRecentLeaves(thirtyDaysAgo);
        for (Leave leave : recentLeaves) {
            Map<String, Object> activity = new HashMap<>();
            activity.put("type", "LEAVE_REQUEST");
            activity.put("message", leave.getEmployee().getFirstName() + " requested " + 
                       leave.getDaysRequested() + " days leave");
            activity.put("timestamp", leave.getCreatedAt());
            activities.add(activity);
        }
        
        // Sort by timestamp and return top 10
        activities.sort((a, b) -> ((LocalDateTime) b.get("timestamp")).compareTo((LocalDateTime) a.get("timestamp")));
        return activities.subList(0, Math.min(activities.size(), 10));
    }
} 