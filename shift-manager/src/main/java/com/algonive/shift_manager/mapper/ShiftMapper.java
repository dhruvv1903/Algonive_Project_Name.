package com.algonive.shift_manager.mapper;

import com.algonive.shift_manager.dto.ShiftDto;
import com.algonive.shift_manager.entity.Shift;
import com.algonive.shift_manager.entity.Employee;

public class ShiftMapper {

    // convert entity -> dto
    public static ShiftDto toDto(Shift s) {
        if (s == null) return null;
        Long employeeId = s.getEmployee() != null ? s.getEmployee().getId() : null;
        return new ShiftDto(s.getId(), s.getStartTime(), s.getEndTime(), s.getNotes(), employeeId);
    }

    // convert dto -> entity (no employee attached)
    public static Shift toEntity(ShiftDto dto) {
        if (dto == null) return null;
        Shift s = new Shift();
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());
        s.setNotes(dto.getNotes());
        // do NOT set employee here (service will attach employee by id)
        return s;
    }

    // optional helper: create entity and attach employee
    public static Shift toEntityWithEmployee(ShiftDto dto, Employee emp) {
        Shift s = toEntity(dto);
        if (s != null) s.setEmployee(emp);
        return s;
    }
}
