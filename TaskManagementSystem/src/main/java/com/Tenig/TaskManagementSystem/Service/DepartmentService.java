package com.Tenig.TaskManagementSystem.Service;

import com.Tenig.TaskManagementSystem.Entity.Department;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentProjectResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentUserResponse;
import com.Tenig.TaskManagementSystem.Entity.mapper.DepartmentMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.DepartmentProjectMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.DepartmentUserMapper;
import com.Tenig.TaskManagementSystem.Exceptions.ResourceNotFoundException;
import com.Tenig.TaskManagementSystem.Repository.DepartmentRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final DepartmentRepo departmentRepo;

    public DepartmentService(DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    public void saveDepartment(DepartmentRequest request) {
        Department department = DepartmentMapper.toEntity(request);
        departmentRepo.save(department);
    }

    public List<DepartmentResponse> getDepartments() {
        List<Department> departments = departmentRepo.findAll();
        return departments.stream().map(DepartmentMapper::toDto).collect(Collectors.toList());
    }

    public DepartmentResponse getDepartmentById(Long id) {
        Department department = departmentRepo.findById(id).orElseThrow(() -> new RuntimeException("Department with ID " + id + " not found."));
        return DepartmentMapper.toDto(department);
    }

    public void deleteDepartment(Long id) {
        departmentRepo.findById(id);
        departmentRepo.deleteById(id);
    }

    public void updateDepartment(Long id, DepartmentRequest request) {
        Department byId = departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department with ID"  + id +  "not found."));
        byId.setName(request.getName());
        departmentRepo.save(byId);
    }

    public List<DepartmentUserResponse> getUsers(Long id) {
        List<User> userEntities = departmentRepo.findAllUsersByDepartmentId(id);
        return userEntities.stream()
                .map(DepartmentUserMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<DepartmentProjectResponse> getProjects(Long id) {
        List<Project> projectEntities = departmentRepo.findAllProjectsByDepartmentId(id);
        return projectEntities.stream()
                .map(DepartmentProjectMapper::toDto)
                .collect(Collectors.toList());

   }
}
