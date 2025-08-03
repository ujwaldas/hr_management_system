package com.hr.repository;

import com.hr.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, UUID> {
    
    // Count attendance for a specific date
    long countByDate(LocalDate date);
    
    // Find attendance by employee and date
    Attendance findByEmployeeIdAndDate(UUID employeeId, LocalDate date);
    
    // Get attendance rate for current month
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.date >= :startDate AND a.date <= :endDate")
    long countAttendanceInPeriod(LocalDate startDate, LocalDate endDate);
    
    // Find recent attendance records
    @Query("SELECT a FROM Attendance a WHERE a.date >= :startDate ORDER BY a.date DESC")
    List<Attendance> findRecentAttendance(LocalDate startDate);
} 