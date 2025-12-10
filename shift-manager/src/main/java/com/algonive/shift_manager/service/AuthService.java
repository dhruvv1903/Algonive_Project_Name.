package com.algonive.shift_manager.service;

import com.algonive.shift_manager.dto.AuthRequest;
import com.algonive.shift_manager.dto.AuthResponse;
import com.algonive.shift_manager.entity.Employee;
import com.algonive.shift_manager.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final EmployeeService employeeService;

    public AuthService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Register a new employee.
     * If you are not using passwords, pass password as null and ignore it.
     * This method will check for existing email and return the saved employee info.
     */
    public AuthResponse register(AuthRequest req) {
        // check if email already exists
        Optional<Employee> existing = employeeService.findByEmail(req.getEmail());
        if (existing.isPresent()) {
            return new AuthResponse(null, null, null, null, "Email already registered");
        }

        Employee emp = new Employee();
        emp.setName("".equals(req.getEmail()) ? "Unnamed" : null); // fallback if you don't collect name here
        // Better: set name from req if your front sends it. Adjust accordingly.
        emp.setEmail(req.getEmail());
        emp.setRole("EMPLOYEE");

        // NOTE: password handling - currently not stored (or store in a field if you added it to Employee)
        // If you want to store password, add a field to Employee and save here (prefer hashing).

        Employee saved = employeeService.createEmployee(emp);

        return new AuthResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole(),
                "Registered successfully");
    }

    /**
     * Simple login:
     * - If you don't use passwords: verify that an employee with the email exists.
     * - If you use passwords: verify password (not implemented here).
     */
    public AuthResponse login(AuthRequest req) {
        Optional<Employee> opt = employeeService.findByEmail(req.getEmail());
        if (opt.isEmpty()) {
            return new AuthResponse(null, null, null, null, "Invalid credentials");
        }

        Employee emp = opt.get();

        // If you stored passwords, check it here.
        // Example (pseudocode): if (!passwordEncoder.matches(req.getPassword(), emp.getPassword())) -> invalid

        return new AuthResponse(emp.getId(), emp.getName(), emp.getEmail(), emp.getRole(), "Login successful");
    }

    /**
     * (Optional) A helper to get a user by id and return AuthResponse
     */
    public AuthResponse toAuthResponse(Employee emp) {
        if (emp == null) throw new ResourceNotFoundException("Employee not found");
        return new AuthResponse(emp.getId(), emp.getName(), emp.getEmail(), emp.getRole(), "OK");
    }
}
