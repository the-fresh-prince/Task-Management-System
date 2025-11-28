package com.Tenig.TaskManagementSystem.Entity.dto;

public class DepartmentUserResponse {
    private String name;
    private String surname;

    public DepartmentUserResponse(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public DepartmentUserResponse() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }
}
