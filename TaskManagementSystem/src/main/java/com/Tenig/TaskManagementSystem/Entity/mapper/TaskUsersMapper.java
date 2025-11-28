package com.Tenig.TaskManagementSystem.Entity.mapper;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskUserResponse;

public class TaskUsersMapper {

    public static TaskUserResponse toDto(User user){
        TaskUserResponse response = new TaskUserResponse();
        response.setUsername(user.getUsername());
        return response;
    }
}
