package com.Tenig.TaskManagementSystem.Entity.dto;

public class ClientProjectResponse {
    private String name;

    public ClientProjectResponse() {
    }
    public ClientProjectResponse(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
