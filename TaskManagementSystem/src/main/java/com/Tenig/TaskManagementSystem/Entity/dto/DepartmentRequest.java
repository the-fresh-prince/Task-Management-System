package com.Tenig.TaskManagementSystem.Entity.dto;

public class DepartmentRequest {
    private String name;

    public DepartmentRequest() {
    }

    public DepartmentRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
