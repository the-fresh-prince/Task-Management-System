package com.Tenig.TaskManagementSystem.Entity.dto;

public class UserProjectResponse {
    private String name;

    public UserProjectResponse(String name) {
        this.name = name;
    }

    public UserProjectResponse() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
