package com.algonive.shift_manager.controller;

import com.algonive.shift_manager.dto.EmployeeDto;
import com.algonive.shift_manager.entity.Employee;
import com.algonive.shift_manager.mapper.EmployeeMapper;
import com.algonive.shift_manager.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    public AuthController(EmployeeService employeeService, EmployeeMapper employeeMapper) {
        this.employeeService = employeeService;
        this.employeeMapper = employeeMapper;
    }

    // REGISTER — creates a new employee
    @PostMapping("/register")
    public ResponseEntity<EmployeeDto> register(@Valid @RequestBody EmployeeDto dto) {
        Employee employee = employeeMapper.toEntity(dto);
        Employee saved = employeeService.createEmployee(employee);
        return ResponseEntity.ok(employeeMapper.toDto(saved));
    }

    // LOGIN — simple: check if email exists
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email) {
        boolean exists = employeeService.findByEmail(email).isPresent();
        if (exists) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.status(401).body("Invalid email");
    }
}
