package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentUserResponse;

public class DepartmentUserMapper {

    public static DepartmentUserResponse toDto(User user){
        DepartmentUserResponse response = new DepartmentUserResponse();
        response.setName(user.getName());
        response.setSurname(user.getSurname());
        return response;
    }
}
