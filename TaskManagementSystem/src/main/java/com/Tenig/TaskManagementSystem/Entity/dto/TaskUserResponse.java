package com.Tenig.TaskManagementSystem.Entity.dto;

public class TaskUserResponse {
    private String username;

    public TaskUserResponse() {
    }

    public TaskUserResponse(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
