package com.algonive.shift_manager.mapper;

import com.algonive.shift_manager.dto.EmployeeDto;
import com.algonive.shift_manager.entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto toDto(Employee employee) {
        if (employee == null) return null;

        EmployeeDto dto = new EmployeeDto();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setRole(employee.getRole());
        return dto;
    }

    public static Employee toEntity(EmployeeDto dto) {
        if (dto == null) return null;

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setRole(dto.getRole());
        return employee;
    }
}
