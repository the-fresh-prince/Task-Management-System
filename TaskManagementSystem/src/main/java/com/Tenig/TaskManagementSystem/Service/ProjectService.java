package com.Tenig.TaskManagementSystem.Service;

import com.Tenig.TaskManagementSystem.Entity.Client;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.*;
import com.Tenig.TaskManagementSystem.Entity.mapper.ProjectMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.ProjectTaskResponseMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.ProjectUsersMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.SearchProjectMapper;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import com.Tenig.TaskManagementSystem.Exceptions.ResourceNotFoundException;
import com.Tenig.TaskManagementSystem.Repository.ClientRepo;
import com.Tenig.TaskManagementSystem.Repository.ProjectRepo;
import com.Tenig.TaskManagementSystem.Repository.TaskRepo;
import com.Tenig.TaskManagementSystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    
    private final ProjectRepo repo;
    private final TaskRepo taskRepo;
    private final ClientRepo clientRepo;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepo repoo, UserRepository userRepository, TaskRepo taskRepo, ClientRepo clientRepo, UserRepository userRepository1) {
        this.repo = repoo;
        this.taskRepo = taskRepo;
        this.clientRepo = clientRepo;
        this.userRepository = userRepository1;
    }

    public void save(ProjectRequest request) {
        Project project = ProjectMapper.toEntity(request);
        Client client = clientRepo.findById(request.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client with ID " + request.getClientId() + " not found."));
        project.setClient(client);
        project.setStartDate(LocalDate.now());
        repo.save(project);
    }

    public ProjectResponse getProjectById(Long id) {
        Project project = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Project with ID " + id + " not found."));
        return ProjectMapper.toDto(project);
    }

    public void deleteProject(Long id) {
        getProjectById(id);
        repo.deleteById(id);
        return;
    }

    public void update(Long id, ProjectRequest request) {
        Project project = repo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Project with ID " + id + " not found."));
        project.setDeadline(request.getDeadline());
        project.setPriority(request.getPriority());
        project.setStatus(request.getStatus());
        repo.save(project);
        return;
    }

    public List<ProjectResponse> getProjects() {
        List<Project>projects = repo.findAll();
        return projects.stream().map(ProjectMapper::toDto).collect(Collectors.toList());
    }

    public void assignTask(Long projectId, Long taskId) {
        Project project = repo.findById(projectId).
                orElseThrow(()-> new ResourceNotFoundException("Project with ID " + projectId + " not found."));

         Task task = taskRepo.findById(taskId).
                orElseThrow(()-> new ResourceNotFoundException("Task with ID " + taskId + " not found."));

        project.setTasks(task);
    }

    public void closeProject(Long projectId,ProjectStatus status) {
        Project project = repo.findById(projectId).
                orElseThrow(()-> new ResourceNotFoundException("Project with ID " + projectId + " not found."));

        project.setStatus(status);
        if (status == ProjectStatus.COMPLETED || status == ProjectStatus.DESTROYED) {
            project.setEndDate(LocalDate.now());
        } else if (status == ProjectStatus.IN_PROGRESS || status == ProjectStatus.ON_HOLD) {
            project.setEndDate(null);
        }

        repo.save(project);
    }

    public List<SearchProjectDto> searchProjects(String name) {
        List<Project> projects = repo.findByNameStartingWithIgnoreCase(name);
        return projects.stream()
                .map(SearchProjectMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<ProjectTasksResponse> getTasksByProjectId(Long projectId) {
        Project project = repo.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project with ID " + projectId + " not found."));

        List<Task> tasks = taskRepo.findByProject(project);
        return tasks.stream()
                .map(ProjectTaskResponseMapper::mapToProjectTasksResponse)
                .collect(Collectors.toList());
    }

    public List<ProjectUsersResponse> getUsersByProjectId(Long projectId) {
        Project project = repo.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project with ID " + projectId + " not found."));

        List<User> users = userRepository.findByAssignedProject(project);
        return users.stream()
                .map(ProjectUsersMapper::toDto)
                .collect(Collectors.toList());
    }
}
