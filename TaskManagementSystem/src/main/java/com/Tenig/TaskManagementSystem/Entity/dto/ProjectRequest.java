package com.Tenig.TaskManagementSystem.Entity.dto;
import com.Tenig.TaskManagementSystem.Enums.ProjectPriority;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;

import java.time.LocalDate;

public class ProjectRequest {
    private String name;
    private String description;
    private LocalDate deadline;
    private ProjectStatus status;
    private ProjectPriority priority;
    private long clientId;

    public ProjectRequest() {

    }

    public ProjectRequest(String name, String description, LocalDate deadline, ProjectStatus status, ProjectPriority priority, long clientId) {
        this.name = name;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
        this.priority = priority;
        this.clientId = clientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public ProjectPriority getPriority() {
        return priority;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
    }

    public long getClientId() {
        return clientId;
    }

    public void setClientId(long clientId) {
        this.clientId = clientId;
    }
}
