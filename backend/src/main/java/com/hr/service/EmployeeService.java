package com.hr.service;

import com.hr.entity.Employee;
import com.hr.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Value("${microservice.email.url:http://localhost:3001}")
    private String emailMicroserviceUrl;

    @Autowired
    private RestTemplate restTemplate;
    
    public Page<Employee> getAllEmployees(Pageable pageable) {
        logger.info("Fetching all employees with pagination");
        return employeeRepository.findAll(pageable);
    }
    
    public Optional<Employee> getEmployeeById(UUID id) {
        logger.info("Fetching employee with ID: {}", id);
        return employeeRepository.findById(id);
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
        
        // Send welcome email via microservice
        sendWelcomeEmail(savedEmployee);
        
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

    private void sendWelcomeEmail(Employee employee) {
        try {
            // Prepare email data
            Map<String, Object> emailData = new HashMap<>();
            emailData.put("employeeEmail", employee.getEmail());
            emailData.put("employeeName", employee.getFirstName() + " " + employee.getLastName());
            emailData.put("employeeId", employee.getEmployeeId());
            emailData.put("department", employee.getDepartment());
            emailData.put("position", employee.getPosition());
            emailData.put("companyName", "HR Management System");

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Create HTTP entity
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(emailData, headers);

            // Call email microservice
            String url = emailMicroserviceUrl + "/api/email/welcome-employee";
            
            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
            
            if (response.getStatusCode().is2xxSuccessful()) {
                System.out.println("Welcome email sent successfully to: " + employee.getEmail());
            } else {
                System.err.println("Failed to send welcome email. Status: " + response.getStatusCode());
            }
            
        } catch (Exception e) {
            // Log error but don't fail the employee creation
            System.err.println("Error sending welcome email: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 