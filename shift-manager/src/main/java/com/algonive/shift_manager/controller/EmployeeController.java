package com.algonive.shift_manager.controller;

import com.algonive.shift_manager.dto.EmployeeDto;
import com.algonive.shift_manager.entity.Employee;
import com.algonive.shift_manager.service.EmployeeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ------------ CREATE EMPLOYEE ------------
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@Valid @RequestBody EmployeeDto dto) {
        Employee employee = convertToEntity(dto);
        Employee saved = employeeService.createEmployee(employee);
        return ResponseEntity.ok(convertToDto(saved));
    }

    // ------------ GET ALL EMPLOYEES ------------
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> list = employeeService.getAllEmployees()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(list);
    }

    // ------------ GET EMPLOYEE BY ID ------------
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(convertToDto(employee));
    }

    // ------------ UPDATE EMPLOYEE ------------
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDto dto
    ) {
        Employee updatedEntity = convertToEntity(dto);
        Employee updated = employeeService.updateEmployee(id, updatedEntity);
        return ResponseEntity.ok(convertToDto(updated));
    }

    // ------------ DELETE EMPLOYEE ------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    // ==========================================
    // DTO ↔ ENTITY CONVERTERS
    // ==========================================

    private EmployeeDto convertToDto(Employee e) {
        EmployeeDto dto = new EmployeeDto();
        dto.setId(e.getId());
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        dto.setRole(e.getRole());
        return dto;
    }

    private Employee convertToEntity(EmployeeDto dto) {
        Employee e = new Employee();
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e.setRole(dto.getRole());
        return e;
    }
}
