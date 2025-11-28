package com.Tenig.TaskManagementSystem.Entity.dto;

public class UserDepartmentResponse {

    private  String name;

    public UserDepartmentResponse() {
    }

    public UserDepartmentResponse(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
