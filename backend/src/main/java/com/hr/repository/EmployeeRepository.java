package com.hr.repository;

import com.hr.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
    
    // Count total employees
    long countByIsActiveTrue();
    
    // Count active employees
    long countByIsActive(Boolean isActive);
    
    // Find employees by department
    List<Employee> findByDepartment(String department);
    
    // Find active employees
    List<Employee> findByIsActiveTrue();
    
    // Find recent employees (last 30 days)
    @Query("SELECT e FROM Employee e WHERE e.createdAt >= :startDate")
    List<Employee> findRecentEmployees(LocalDateTime startDate);
    
    // Get total salary sum
    @Query("SELECT COALESCE(SUM(e.salary), 0) FROM Employee e WHERE e.isActive = true")
    BigDecimal getTotalSalary();
}
