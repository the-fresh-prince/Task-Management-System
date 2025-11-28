package com.Tenig.TaskManagementSystem.Entity.dto;

public class SearchUserDTO {
    private int id;
    private String nationalId;
    private String name;

    public SearchUserDTO() {
    }

    public SearchUserDTO(int id, String nationalId, String name) {
        this.id = id;
        this.nationalId = nationalId;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
