package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentProjectResponse;

public class DepartmentProjectMapper {

    public static DepartmentProjectResponse toDto(Project departmentProject){
        DepartmentProjectResponse response = new DepartmentProjectResponse();
        response.setId(departmentProject.getId());
        response.setName(departmentProject.getName());
        return response;
    }
}
