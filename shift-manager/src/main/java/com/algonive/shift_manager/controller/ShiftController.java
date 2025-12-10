package com.algonive.shift_manager.controller;

import com.algonive.shift_manager.dto.ShiftDto;
import com.algonive.shift_manager.entity.Shift;
import com.algonive.shift_manager.mapper.ShiftMapper;
import com.algonive.shift_manager.service.ShiftService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/shifts")
public class ShiftController {

    private final ShiftService shiftService;

    public ShiftController(ShiftService shiftService) {
        this.shiftService = shiftService;
    }

    // Create a shift for a specific employee (employeeId in path)
    @PostMapping("/employee/{employeeId}")
    public ResponseEntity<ShiftDto> createShiftForEmployee(
            @PathVariable Long employeeId,
            @Valid @RequestBody ShiftDto dto
    ) {
        // prefer path employeeId — override dto if necessary
        dto.setEmployeeId(employeeId);

        Shift entity = ShiftMapper.toEntity(dto);
        Shift saved = shiftService.createShift(employeeId, entity);

        ShiftDto out = ShiftMapper.toDto(saved);
        return ResponseEntity.created(URI.create("/shifts/" + out.getId())).body(out);
    }

    // Get shift by id
    @GetMapping("/{id}")
    public ResponseEntity<ShiftDto> getShiftById(@PathVariable Long id) {
        Shift s = shiftService.getShiftById(id);
        return ResponseEntity.ok(ShiftMapper.toDto(s));
    }

    // Get all shifts
    @GetMapping
    public ResponseEntity<List<ShiftDto>> getAllShifts() {
        List<ShiftDto> list = shiftService.getAllShifts()
                .stream()
                .map(ShiftMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    // Get shifts for an employee
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<ShiftDto>> getShiftsByEmployee(@PathVariable Long employeeId) {
        List<ShiftDto> list = shiftService.getShiftsByEmployee(employeeId)
                .stream()
                .map(ShiftMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    // Update shift
    @PutMapping("/{id}")
    public ResponseEntity<ShiftDto> updateShift(
            @PathVariable Long id,
            @Valid @RequestBody ShiftDto dto
    ) {
        Shift entity = ShiftMapper.toEntity(dto);
        Shift updated = shiftService.updateShift(id, entity);
        return ResponseEntity.ok(ShiftMapper.toDto(updated));
    }

    // Delete shift
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShift(@PathVariable Long id) {
        shiftService.deleteShift(id);
        return ResponseEntity.noContent().build();
    }
}
