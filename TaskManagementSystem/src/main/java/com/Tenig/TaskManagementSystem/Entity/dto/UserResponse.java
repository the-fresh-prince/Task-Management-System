package com.Tenig.TaskManagementSystem.Entity.dto;

import com.Tenig.TaskManagementSystem.Enums.Role;

public class UserResponse {
    private int id;
    private java.lang.String nationalID;
    private java.lang.String name;
    private java.lang.String surname;
    private java.lang.String username;
    private java.lang.String email;
    private UserDepartmentResponse department;
    private Role string;
    private UserProjectResponse assignedProject;

    public UserResponse(int id, java.lang.String nationalID, java.lang.String name, java.lang.String surname, java.lang.String username, java.lang.String email, UserDepartmentResponse department, Role string, UserProjectResponse assignedProject) {
        this.id = id;
        this.nationalID = nationalID;
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.email = email;
        this.department = department;
        this.string = string;
        this.assignedProject = assignedProject;
        }

    public UserResponse() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public java.lang.String getNationalID() {
        return nationalID;
    }

    public void setNationalID(java.lang.String nationalID) {
        this.nationalID = nationalID;
    }

    public java.lang.String getName() {
        return name;
    }

    public void setName(java.lang.String name) {
        this.name = name;
    }

    public java.lang.String getSurname() {
        return surname;
    }

    public void setSurname(java.lang.String surname) {
        this.surname = surname;
    }

    public java.lang.String getUsername() {
        return username;
    }

    public void setUsername(java.lang.String username) {
        this.username = username;
    }

    public java.lang.String getEmail() {
        return email;
    }

    public void setEmail(java.lang.String email) {
        this.email = email;
    }

    public UserDepartmentResponse getDepartment() {
        return department;
    }

    public void setDepartment(UserDepartmentResponse department) {
        this.department = department;
    }

    public Role getRole() {
        return string;
    }

    public void setRole(Role string) {
        this.string = string;
    }

    public UserProjectResponse getAssignedProject() {
        return assignedProject;
    }

    public void setAssignedProject(UserProjectResponse assignedProject) {
        this.assignedProject = assignedProject;
    }
}
