package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskResponse;

public class TaskMapper {

    public static TaskResponse toTaskResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setTaskId(task.getJobID());
        response.setTaskName(task.getJobName());
        response.setProject(TaskProjectMapper.toTaskProjectResponse(task.getProject()));
        response.setAssignedTo(TaskUsersMapper.toDto(task.getAssignedTo()));
        response.setDescription(task.getDescription());
        response.setExpectedTime(task.getExpectedTime());
        response.setStartDate(task.getStartDate());
        response.setEndDate(task.getEndDate());
        response.setTaskStatus(task.getTaskStatus());
        response.setTaskPriority(task.getTaskPriority());
        return response;

    }

    public static Task toEntity(TaskRequest request) {
        Task task = new Task();
        task.setJobName(request.getJobName());
        task.setDescription(request.getDescription());
        task.setTaskStatus(request.getTaskStatus());
        task.setTaskPriority(request.getTaskPriority());
        task.setExpectedTime(request.getExpectedTime());
        return task;
    }
}
