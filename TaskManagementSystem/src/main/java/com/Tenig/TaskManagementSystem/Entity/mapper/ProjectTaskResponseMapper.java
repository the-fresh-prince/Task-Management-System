package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.dto.ProjectTasksResponse;

public class ProjectTaskResponseMapper {

    public static ProjectTasksResponse mapToProjectTasksResponse(Task task) {
        ProjectTasksResponse response = new ProjectTasksResponse();
        response.setTaskid(task.getJobID());
        response.setTaskName(task.getJobName());
        return response;
    }
}
