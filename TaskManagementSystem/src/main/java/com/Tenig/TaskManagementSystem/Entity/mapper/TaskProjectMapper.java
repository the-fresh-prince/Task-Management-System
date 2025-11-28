package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskProjectResponse;

public class TaskProjectMapper {

    public static TaskProjectResponse toTaskProjectResponse(Project project) {
        TaskProjectResponse response = new TaskProjectResponse();
        response.setProjectName(project.getName());
        return response;
    }
}
