package com.hr.repository;

import com.hr.entity.Leave;
import com.hr.entity.Leave.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, UUID> {
    
    // Count leaves by status
    long countByStatus(LeaveStatus status);
    
    // Find pending leaves
    List<Leave> findByStatus(LeaveStatus status);
    
    // Find leaves by employee
    List<Leave> findByEmployeeId(UUID employeeId);
    
    // Find recent leaves
    @Query("SELECT l FROM Leave l WHERE l.createdAt >= :startDate ORDER BY l.createdAt DESC")
    List<Leave> findRecentLeaves(LocalDateTime startDate);
}
