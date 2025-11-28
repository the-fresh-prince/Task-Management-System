package com.Tenig.TaskManagementSystem.Entity.dto;

public class TaskProjectResponse {
    private String projectName;

    public TaskProjectResponse(String projectName) {
        this.projectName = projectName;
    }

    public TaskProjectResponse() {
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
}
