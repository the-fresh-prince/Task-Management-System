package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.UserProjectResponse;

public class UserProjectMapper {

    public static UserProjectResponse toDto(Project project){
        if (project == null){return null;}
        UserProjectResponse response = new UserProjectResponse();
        response.setName(project.getName());
        return response;
    }
}
