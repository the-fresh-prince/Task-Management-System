package com.Tenig.TaskManagementSystem.Entity.dto;

import com.Tenig.TaskManagementSystem.Entity.Project;

import java.util.List;

public class ClientResponse {
    private Long id;
    private String contactPerson;

    private String email;

    private String phone;

    private String companyName;

    private String address;
    private List<Project> projects;

    public ClientResponse() {
    }

    public ClientResponse(Long id, String contactPerson, String email, String phone, String companyName, String address, List<Project> projects) {
        this.id = id;
        this.contactPerson = contactPerson;
        this.email = email;
        this.phone = phone;
        this.companyName = companyName;
        this.address = address;
        this.projects = projects;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
