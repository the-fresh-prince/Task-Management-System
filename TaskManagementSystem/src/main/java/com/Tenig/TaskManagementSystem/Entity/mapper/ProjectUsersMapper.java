package com.Tenig.TaskManagementSystem.Entity.mapper;


import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.ProjectUsersResponse;

public class ProjectUsersMapper {

    public static ProjectUsersResponse toDto(User user){
        if (user == null){return null;}
        ProjectUsersResponse response = new ProjectUsersResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        return response;
    }
}
