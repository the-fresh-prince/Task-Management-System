package com.Tenig.TaskManagementSystem.Entity.dto;
import com.Tenig.TaskManagementSystem.Enums.ProjectPriority;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;

import java.time.LocalDate;
import java.util.Date;

public class TaskRequest {

    private String jobName;
    private String description;
    private ProjectStatus taskStatus;
    private ProjectPriority taskPriority;
    private LocalDate expectedTime;
    private long projectId;
    private long userId;

    public TaskRequest() {
    }

    public TaskRequest(String jobName, String description, ProjectStatus taskStatus, ProjectPriority taskPriority, LocalDate expectedTime, long projectId, long userId) {
        this.jobName = jobName;
        this.description = description;
        this.taskStatus = taskStatus;
        this.taskPriority = taskPriority;
        this.expectedTime = expectedTime;
        this.projectId = projectId;
        this.userId = userId;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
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

    public long getProjectId() {
        return projectId;
    }

    public void setProjectId(long projectId) {
        this.projectId = projectId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }
}
