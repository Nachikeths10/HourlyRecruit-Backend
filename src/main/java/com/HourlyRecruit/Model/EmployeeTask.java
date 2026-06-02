package com.HourlyRecruit.Model;

import java.time.LocalDateTime;

import com.HourlyRecruit.Enums.WorkStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_tasks")
public class EmployeeTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workId;

    private Long employeeId;

    private String employeeName;

    private String workTitle;

    private LocalDateTime assignStartTime;

    private LocalDateTime assignEndTime;

    private LocalDateTime completedTime;

    @Enumerated(EnumType.STRING)
    private WorkStatus workStatus;

    public EmployeeTask() {
    }

    public Long getWorkId() {
        return workId;
    }

    public void setWorkId(Long workId) {
        this.workId = workId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(
            String employeeName) {

        this.employeeName = employeeName;
    }

    public String getWorkTitle() {
        return workTitle;
    }

    public void setWorkTitle(
            String workTitle) {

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

    public LocalDateTime getCompletedTime() {
        return completedTime;
    }

    public void setCompletedTime(
            LocalDateTime completedTime) {

        this.completedTime = completedTime;
    }

    public WorkStatus getWorkStatus() {
        return workStatus;
    }

    public void setWorkStatus(
            WorkStatus workStatus) {

        this.workStatus = workStatus;
    }
}