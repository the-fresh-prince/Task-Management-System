package com.Tenig.TaskManagementSystem.Service;

import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.*;
import com.Tenig.TaskManagementSystem.Entity.mapper.DepartmentProjectMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.SearchUserMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.UserMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.UserTasksResponseMapper;
import com.Tenig.TaskManagementSystem.Enums.Role;
import com.Tenig.TaskManagementSystem.Exceptions.ResourceNotFoundException;
import com.Tenig.TaskManagementSystem.Repository.DepartmentRepo;
import com.Tenig.TaskManagementSystem.Repository.ProjectRepo;
import com.Tenig.TaskManagementSystem.Repository.TaskRepo;
import com.Tenig.TaskManagementSystem.Repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final DepartmentRepo departmentRepo;
    private final ProjectRepo projectRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, DepartmentRepo departmentRepo, ProjectRepo projectRepo, TaskRepo taskRepo, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.departmentRepo = departmentRepo;
        this.projectRepo = projectRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse saveUser(UserRequest request) {

        var departmentId = request.getDepartmentId();
        var department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department with id " + departmentId + " could not be found"));

        var user = UserMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Encode password
        user.setDepartment(department);

        var savedUsed = userRepository.save(user); // Save once after setting the department
        return UserMapper.toDto(savedUsed);
    }

    public Page<UserResponse> getUsers(int pageNo, int pageSize) {
        Pageable pageable = Pageable.ofSize(pageSize).withPage(pageNo);
        Page<User> users = userRepository.findAll(pageable);
        return users.map(UserMapper::toDto);
    }
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user with id " + id + " could not be found"));
        return UserMapper.toDto(user);
    }

    public void updateUser(Long id, UserRequest request) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user with id " + id + " could not be found"));
        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user with id " + id + " could not be found"));
        userRepository.delete(user);
    }

    public void assignRole(Long id, Role string) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " could not be found"));
        user.setRole(string);
        userRepository.save(user);
    }

    public void assignProject(Long userId, Long projectId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + userId + " could not be found"));

        var project = projectRepo.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project with id " + projectId + " could not be found"));

        user.setAssignedProject(project);
        userRepository.save(user);
    }

    public List<UserTasksResponse> getUserTasks(Long userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + userId + " could not be found"));
        var tasks = userRepository.findAllTasksByUserId(userId);
        return tasks.stream().map(UserTasksResponseMapper::toDto).collect(Collectors.toList());
    }

    public DepartmentProjectResponse getProjects(Long userId) {
        var projectEntity = userRepository.findProjectByUserId(userId);
        if (projectEntity == null) {
            throw new ResourceNotFoundException("Project with user id " + userId + " could not be found");
        }
        return DepartmentProjectMapper.toDto(projectEntity);
    }

    public List<SearchUserDTO> searchUsers(String name) {
        List<User> users = userRepository.findByNameStartingWithIgnoreCase(name);
        return users.stream()
                .map(SearchUserMapper::dto)
                .collect(Collectors.toList());
    }


}