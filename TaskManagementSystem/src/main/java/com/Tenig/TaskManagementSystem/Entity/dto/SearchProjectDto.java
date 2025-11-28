package com.Tenig.TaskManagementSystem.Entity.dto;

public class SearchProjectDto {
    private Long id;
    private String name;

    public SearchProjectDto() {
    }
    public SearchProjectDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
