package com.HourlyRecruit.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.HourlyRecruit.Dto.TaskAssignRequestDTO;
import com.HourlyRecruit.Dto.TaskStatusUpdateDTO;
import com.HourlyRecruit.Model.EmployeeTask;
import com.HourlyRecruit.Service.EmployeeTaskService;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "*")
public class EmployeeTaskController {

    @Autowired
    private EmployeeTaskService service;

    // MANAGER ASSIGN TASK
    @PostMapping("/assign")
    public EmployeeTask assignTask(
            @RequestBody TaskAssignRequestDTO dto) {

        return service.assignTask(dto);
    }

    // EMPLOYEE DASHBOARD
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeTask> getEmployeeTasks(
            @PathVariable Long employeeId) {

        return service.getEmployeeTasks(
                employeeId);
    }

    // MANAGER VIEW ALL TASKS
    @GetMapping("/all")
    public List<EmployeeTask> getAllTasks() {

        return service.getAllTasks();
    }

    // UPDATE STATUS
    @PutMapping("/status/{workId}")
    public EmployeeTask updateStatus(
            @PathVariable Long workId,
            @RequestBody TaskStatusUpdateDTO dto) {

        return service.updateTaskStatus(
                workId,
                dto.getWorkStatus());
    }
}