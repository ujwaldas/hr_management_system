package com.hr.controller;

import com.hr.entity.Employee;
import com.hr.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee Management", description = "Employee management APIs")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;
    
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Get all employees", description = "Get paginated list of all employees")
    public ResponseEntity<?> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        logger.info("=== GET ALL EMPLOYEES API CALL ===");
        logger.info("Page: {}, Size: {}", page, size);
        
        try {
            Pageable pageable = PageRequest.of(page, size);
            Page<Employee> employees = employeeService.getAllEmployees(pageable);
            return ResponseEntity.ok(employees);
        } catch (Exception e) {
            logger.error("🔴 Error fetching employees", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to fetch employees"));
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Get employee by ID", description = "Get employee details by ID")
    public ResponseEntity<?> getEmployeeById(@PathVariable UUID id) {
        logger.info("=== GET EMPLOYEE BY ID API CALL ===");
        logger.info("Employee ID: {}", id);
        
        try {
            Employee employee = employeeService.getEmployeeById(id);
            if (employee == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Employee not found"));
            }
            return ResponseEntity.ok(employee);
        } catch (Exception e) {
            logger.error("🔴 Error fetching employee with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to fetch employee"));
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Create employee", description = "Create a new employee")
    public ResponseEntity<?> createEmployee(@Valid @RequestBody Employee employee) {
        logger.info("=== CREATE EMPLOYEE API CALL ===");
        logger.info("Employee: {} {}", employee.getFirstName(), employee.getLastName());
        
        try {
            Employee createdEmployee = employeeService.createEmployee(employee);
            logger.info("✅ Employee created successfully: {}", createdEmployee.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
        } catch (Exception e) {
            logger.error("🔴 Error creating employee", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to create employee: " + e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Update employee", description = "Update employee details")
    public ResponseEntity<?> updateEmployee(@PathVariable UUID id, @Valid @RequestBody Employee employee) {
        logger.info("=== UPDATE EMPLOYEE API CALL ===");
        logger.info("Employee ID: {}", id);
        
        try {
            Employee updatedEmployee = employeeService.updateEmployee(id, employee);
            if (updatedEmployee == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Employee not found"));
            }
            logger.info("✅ Employee updated successfully: {}", id);
            return ResponseEntity.ok(updatedEmployee);
        } catch (Exception e) {
            logger.error("🔴 Error updating employee with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to update employee"));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @Operation(summary = "Delete employee", description = "Delete employee by ID")
    public ResponseEntity<?> deleteEmployee(@PathVariable UUID id) {
        logger.info("=== DELETE EMPLOYEE API CALL ===");
        logger.info("Employee ID: {}", id);
        
        try {
            boolean deleted = employeeService.deleteEmployee(id);
            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Employee not found"));
            }
            logger.info("✅ Employee deleted successfully: {}", id);
            return ResponseEntity.ok(Map.of("message", "Employee deleted successfully"));
        } catch (Exception e) {
            logger.error("🔴 Error deleting employee with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Failed to delete employee"));
        }
    }
} 