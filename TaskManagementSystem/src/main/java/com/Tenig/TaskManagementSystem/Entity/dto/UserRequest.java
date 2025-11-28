package com.Tenig.TaskManagementSystem.Entity.dto;

import com.Tenig.TaskManagementSystem.Enums.Role;

import java.util.Date;

public class UserRequest {
    private java.lang.String nationalID;
    private java.lang.String name;
    private java.lang.String surname;
    private java.lang.String username;
    private java.lang.String email;
    private String password;
    private Date dateOfBirth;
    private Role role;
    private long departmentId;

    public UserRequest() {
    }

    public UserRequest(String nationalID, String name, String surname, String username, String email, String password, Date dateOfBirth, Role role, long departmentId) {
        this.nationalID = nationalID;
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.email = email;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.role = role;
        this.departmentId = departmentId;
    }

    public String getNationalID() {
        return nationalID;
    }

    public void setNationalID(String nationalID) {
        this.nationalID = nationalID;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(long departmentId) {
        this.departmentId = departmentId;
    }
}
