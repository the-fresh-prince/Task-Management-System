package com.Tenig.TaskManagementSystem.Entity.mapper;
import com.Tenig.TaskManagementSystem.Entity.Department;
import com.Tenig.TaskManagementSystem.Entity.dto.UserDepartmentResponse;

public class UserDepartmentMapper {

    public static UserDepartmentResponse toDto(Department department){
        if (department == null){return null;}
        UserDepartmentResponse response = new UserDepartmentResponse();
        response.setName(department.getName());
        return response;
    }
}
