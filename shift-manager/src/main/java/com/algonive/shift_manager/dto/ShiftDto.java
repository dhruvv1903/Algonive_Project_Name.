package com.algonive.shift_manager.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ShiftDto {

    private Long id;

    @NotNull(message = "startTime is required")
    private LocalDateTime startTime;

    @NotNull(message = "endTime is required")
    private LocalDateTime endTime;

    private String notes;

    @NotNull(message = "employeeId is required")
    private Long employeeId;

    public ShiftDto() {
        // no-arg required for Jackson
    }

    // FULL constructor — matches the signature that caused the error
    public ShiftDto(Long id, LocalDateTime startTime, LocalDateTime endTime, String notes, Long employeeId) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.notes = notes;
        this.employeeId = employeeId;
    }

    // convenience constructor without id
    public ShiftDto(LocalDateTime startTime, LocalDateTime endTime, String notes, Long employeeId) {
        this(null, startTime, endTime, notes, employeeId);
    }

    // getters / setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
}
