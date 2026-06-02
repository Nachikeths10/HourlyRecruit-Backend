package com.HourlyRecruit.Dto;

import com.HourlyRecruit.Enums.WorkStatus;

public class TaskStatusUpdateDTO {

    private WorkStatus workStatus;

    public WorkStatus getWorkStatus() {
        return workStatus;
    }

    public void setWorkStatus(
            WorkStatus workStatus) {

        this.workStatus = workStatus;
    }
}