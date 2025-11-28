package com.Tenig.TaskManagementSystem.Entity.dto;
import com.Tenig.TaskManagementSystem.Entity.Project;
import java.util.List;

public class DepartmentResponse {

    private long id;
    private String name;

    public DepartmentResponse() {
    }
    public DepartmentResponse(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
