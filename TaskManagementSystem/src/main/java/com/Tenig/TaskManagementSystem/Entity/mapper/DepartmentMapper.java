package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Department;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentUserResponse;

import java.util.List;
import java.util.stream.Collectors;

public class DepartmentMapper {

    public static Department toEntity(DepartmentRequest request){
        Department department = new Department();
        department.setName(request.getName());
        return department;
    }

    public static DepartmentResponse toDto(Department department){
        if (department == null) {
            return null;
        }

        DepartmentResponse response = new DepartmentResponse();
        response.setId(department.getId());
        response.setName(department.getName());
        return response;
    }
}
