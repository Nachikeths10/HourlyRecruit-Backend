package com.HourlyRecruit.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HourlyRecruit.Dto.TaskAssignRequestDTO;
import com.HourlyRecruit.Enums.WorkStatus;
import com.HourlyRecruit.Exception.ResourceNotFoundException;
import com.HourlyRecruit.Model.EmployeeTask;
import com.HourlyRecruit.Repository.EmployeeTaskRepository;

@Service
public class EmployeeTaskService {

    @Autowired
    private EmployeeTaskRepository repository;

    // MANAGER ASSIGN TASK
    public EmployeeTask assignTask(
            TaskAssignRequestDTO dto) {

        EmployeeTask task =
                new EmployeeTask();

        task.setEmployeeId(
                dto.getEmployeeId());

        task.setEmployeeName(
                dto.getEmployeeName());

        task.setWorkTitle(
                dto.getWorkTitle());

        task.setAssignStartTime(
                dto.getAssignStartTime());

        task.setAssignEndTime(
                dto.getAssignEndTime());

        task.setWorkStatus(
                WorkStatus.PENDING);

        return repository.save(task);
    }

    // EMPLOYEE DASHBOARD
    public List<EmployeeTask> getEmployeeTasks(
            Long employeeId) {

        return repository.findByEmployeeId(
                employeeId);
    }

    // MANAGER VIEW ALL TASKS
    public List<EmployeeTask> getAllTasks() {

        return repository.findAll();
    }

    // UPDATE STATUS
    public EmployeeTask updateTaskStatus(

            Long workId,

            WorkStatus status) {

        EmployeeTask task =
                repository.findById(workId)

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                "Task not found"));

        LocalDateTime currentTime =
                LocalDateTime.now();

        // TIME VALIDATION
        if(currentTime.isAfter(
                task.getAssignEndTime())

                && status ==
                WorkStatus.COMPLETED) {

            task.setWorkStatus(

                    WorkStatus
                    .COMPLETED_BUT_INVALID);

            task.setCompletedTime(
                    currentTime);

            return repository.save(task);
        }

        // NORMAL UPDATE
        task.setWorkStatus(status);

        task.setCompletedTime(
                currentTime);

        return repository.save(task);
    }
}