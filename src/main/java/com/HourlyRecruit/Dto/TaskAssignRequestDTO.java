package com.HourlyRecruit.Dto;

import java.time.LocalDateTime;

public class TaskAssignRequestDTO {

    private Long employeeId;

    private String employeeName;

    private String workTitle;

    private LocalDateTime assignStartTime;

    private LocalDateTime assignEndTime;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getWorkTitle() {
        return workTitle;
    }

    public void setWorkTitle(String workTitle) {
        this.workTitle = workTitle;
    }

    public LocalDateTime getAssignStartTime() {
        return assignStartTime;
    }

    public void setAssignStartTime(
            LocalDateTime assignStartTime) {

        this.assignStartTime = assignStartTime;
    }

    public LocalDateTime getAssignEndTime() {
        return assignEndTime;
    }

    public void setAssignEndTime(
            LocalDateTime assignEndTime) {

        this.assignEndTime = assignEndTime;
    }
}