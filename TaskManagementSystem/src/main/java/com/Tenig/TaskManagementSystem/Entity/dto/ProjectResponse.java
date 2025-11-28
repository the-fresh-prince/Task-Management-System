package com.Tenig.TaskManagementSystem.Entity.dto;

import com.Tenig.TaskManagementSystem.Entity.Client;
import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Enums.ProjectPriority;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;

import java.time.LocalDate;
import java.util.List;

public class ProjectResponse {
    private Long id;
    private String name;
    private String description;
    private ProjectStatus status;
    private ProjectPriority priority;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate deadline;
    private ClientProjectResponse client;

    public ProjectResponse() {
    }

    public ProjectResponse(Long id, String name, String description, ProjectStatus status, ProjectPriority priority, LocalDate startDate, LocalDate endDate, LocalDate deadline, ClientProjectResponse client) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.startDate = startDate;
        this.endDate = endDate;
        this.deadline = deadline;
        this.client = client;
    }

    public ProjectResponse(Long id) {
        this.id = id;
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

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public ClientProjectResponse getClient() {
        return client;
    }

    public void setClient(ClientProjectResponse client) {
        this.client = client;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
