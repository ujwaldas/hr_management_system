package com.hr.service;

import com.hr.entity.Employee;
import com.hr.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    public Page<Employee> getAllEmployees(Pageable pageable) {
        logger.info("Fetching all employees with pagination");
        return employeeRepository.findAll(pageable);
    }
    
    public Employee getEmployeeById(UUID id) {
        logger.info("Fetching employee with ID: {}", id);
        return employeeRepository.findById(id).orElse(null);
    }
    
    public Employee createEmployee(Employee employee) {
        logger.info("Creating new employee: {} {}", employee.getFirstName(), employee.getLastName());
        
        // Generate employee ID if not provided
        if (employee.getEmployeeId() == null || employee.getEmployeeId().trim().isEmpty()) {
            String employeeId = generateEmployeeId();
            employee.setEmployeeId(employeeId);
        }
        
        // Set default values
        if (employee.getIsActive() == null) {
            employee.setIsActive(true);
        }
        
        if (employee.getHireDate() == null) {
            employee.setHireDate(LocalDate.now());
        }
        
        Employee savedEmployee = employeeRepository.save(employee);
        logger.info("Employee created successfully with ID: {}", savedEmployee.getId());
        return savedEmployee;
    }
    
    public Employee updateEmployee(UUID id, Employee employeeDetails) {
        logger.info("Updating employee with ID: {}", id);
        
        Employee existingEmployee = employeeRepository.findById(id).orElse(null);
        if (existingEmployee == null) {
            logger.warn("Employee not found with ID: {}", id);
            return null;
        }
        
        // Update fields
        existingEmployee.setFirstName(employeeDetails.getFirstName());
        existingEmployee.setLastName(employeeDetails.getLastName());
        existingEmployee.setEmail(employeeDetails.getEmail());
        existingEmployee.setPhone(employeeDetails.getPhone());
        existingEmployee.setDateOfBirth(employeeDetails.getDateOfBirth());
        existingEmployee.setHireDate(employeeDetails.getHireDate());
        existingEmployee.setDepartment(employeeDetails.getDepartment());
        existingEmployee.setPosition(employeeDetails.getPosition());
        existingEmployee.setSalary(employeeDetails.getSalary());
        existingEmployee.setAddress(employeeDetails.getAddress());
        existingEmployee.setEmergencyContact(employeeDetails.getEmergencyContact());
        existingEmployee.setEmergencyPhone(employeeDetails.getEmergencyPhone());
        existingEmployee.setIsActive(employeeDetails.getIsActive());
        
        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        logger.info("Employee updated successfully with ID: {}", id);
        return updatedEmployee;
    }
    
    public boolean deleteEmployee(UUID id) {
        logger.info("Deleting employee with ID: {}", id);
        
        Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee == null) {
            logger.warn("Employee not found with ID: {}", id);
            return false;
        }
        
        employeeRepository.delete(employee);
        logger.info("Employee deleted successfully with ID: {}", id);
        return true;
    }
    
    public List<Employee> getActiveEmployees() {
        logger.info("Fetching active employees");
        return employeeRepository.findByIsActiveTrue();
    }
    
    private String generateEmployeeId() {
        // Generate a unique employee ID (you can customize this logic)
        String timestamp = String.valueOf(System.currentTimeMillis());
        return "EMP" + timestamp.substring(timestamp.length() - 6);
    }
} 