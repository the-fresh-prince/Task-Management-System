package com.Tenig.TaskManagementSystem.Entity.dto;
import com.Tenig.TaskManagementSystem.Enums.ProjectPriority;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;

import java.time.LocalDate;

public class TaskResponse {

    private int taskId;
    private String taskName;
    private TaskProjectResponse project;
    private TaskUserResponse assignedTo;
    private String description;
    private ProjectStatus taskStatus;
    private ProjectPriority taskPriority;
    private LocalDate expectedTime;
    private LocalDate startDate;
    private LocalDate endDate;

    public TaskResponse() {
    }
    public TaskResponse(int taskId, String taskName, TaskProjectResponse project, TaskUserResponse assignedTo, String description, ProjectStatus taskStatus, ProjectPriority taskPriority, LocalDate expectedTime, LocalDate startDate, LocalDate endDate) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.project = project;
        this.assignedTo = assignedTo;
        this.description = description;
        this.taskStatus = taskStatus;
        this.taskPriority = taskPriority;
        this.expectedTime = expectedTime;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public TaskProjectResponse getProject() {
        return project;
    }

    public void setProject(TaskProjectResponse project) {
        this.project = project;
    }

    public TaskUserResponse getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(TaskUserResponse assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(ProjectStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public ProjectPriority getTaskPriority() {
        return taskPriority;
    }

    public void setTaskPriority(ProjectPriority taskPriority) {
        this.taskPriority = taskPriority;
    }

    public LocalDate getExpectedTime() {
        return expectedTime;
    }

    public void setExpectedTime(LocalDate expectedTime) {
        this.expectedTime = expectedTime;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
