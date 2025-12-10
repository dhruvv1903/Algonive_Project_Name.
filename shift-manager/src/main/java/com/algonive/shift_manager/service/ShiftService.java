package com.algonive.shift_manager.service;

import com.algonive.shift_manager.entity.Shift;
import com.algonive.shift_manager.entity.Employee;
import com.algonive.shift_manager.repository.ShiftRepository;
import com.algonive.shift_manager.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShiftService {

    private final ShiftRepository shiftRepository;
    private final EmployeeService employeeService;

    public ShiftService(ShiftRepository shiftRepository, EmployeeService employeeService) {
        this.shiftRepository = shiftRepository;
        this.employeeService = employeeService;
    }

    public Shift createShift(Long employeeId, Shift shift) {
        Employee employee = employeeService.getEmployeeById(employeeId);
        shift.setEmployee(employee);
        return shiftRepository.save(shift);
    }

    public Shift getShiftById(Long id) {
        return shiftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found with id " + id));
    }

    public List<Shift> getAllShifts() {
        return shiftRepository.findAll();
    }

    public List<Shift> getShiftsByEmployee(Long employeeId) {
        employeeService.getEmployeeById(employeeId); // verify employee exists
        return shiftRepository.findByEmployeeId(employeeId);
    }

    public Shift updateShift(Long id, Shift updatedShift) {
        Shift existing = getShiftById(id);

        existing.setStartTime(updatedShift.getStartTime());
        existing.setEndTime(updatedShift.getEndTime());
        existing.setNotes(updatedShift.getNotes());

        return shiftRepository.save(existing);
    }

    public void deleteShift(Long id) {
        Shift shift = getShiftById(id);
        shiftRepository.delete(shift);
    }
}
