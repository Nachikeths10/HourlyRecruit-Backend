package com.HourlyRecruit.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HourlyRecruit.Model.EmployeeTask;

public interface EmployeeTaskRepository
        extends JpaRepository<EmployeeTask, Long> {

    List<EmployeeTask> findByEmployeeId(
            Long employeeId);

}