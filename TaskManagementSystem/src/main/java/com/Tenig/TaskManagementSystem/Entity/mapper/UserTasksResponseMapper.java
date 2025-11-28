package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.dto.UserTasksResponse;

public class UserTasksResponseMapper {

    public static UserTasksResponse toDto(Task task) {
        UserTasksResponse response = new UserTasksResponse();
        response.setJobName(task.getJobName());
        response.setTaskStatus(task.getTaskStatus());
        return response;
    }
}
