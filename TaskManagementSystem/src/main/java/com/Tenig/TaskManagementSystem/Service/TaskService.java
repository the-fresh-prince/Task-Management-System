package com.Tenig.TaskManagementSystem.Service;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskResponse;
import com.Tenig.TaskManagementSystem.Entity.mapper.TaskMapper;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import com.Tenig.TaskManagementSystem.Repository.ProjectRepo;
import com.Tenig.TaskManagementSystem.Repository.TaskRepo;
import com.Tenig.TaskManagementSystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepo repo;
    private final UserRepository userRepository;
    private final ProjectRepo projectRepo;

    public TaskService(TaskRepo repo, UserRepository userRepository, ProjectRepo projectRepo) {
        this.repo = repo;
        this.userRepository = userRepository;
        this.projectRepo = projectRepo;
    }

    public void save(TaskRequest request) {
        // Check if the user exists
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found."));

        // Check if the Project exists
        Project project = projectRepo.findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project with ID " + request.getProjectId() + " not found."));

        Task task = TaskMapper.toEntity(request);
        task.setStartDate(LocalDate.now());
        task.setAssignedTo(user);
        task.setProject(project);
        repo.save(task);
    }

    public List<TaskResponse> findAll() {
        List<Task> tasks = repo.findAll();
        return tasks.stream().map(TaskMapper::toTaskResponse).collect(Collectors.toList());
    }

    public TaskResponse findById(Long id) {
        Task task = repo.findById(id).orElseThrow(() -> new RuntimeException("Task with ID " + id + " not found."));
        return TaskMapper.toTaskResponse(task);
    }

    public void update(Long id, TaskRequest request) {
        Task task = repo.findById(id).orElseThrow(() -> new RuntimeException("Task with ID " + id + " not found."));
        task.setTaskStatus(request.getTaskStatus());
        task.setTaskPriority(request.getTaskPriority());
        task.setExpectedTime(request.getExpectedTime());
        repo.save(task);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public void assignTask(Long taskId, Long userId) {
        Task task = repo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task with ID " + taskId + " not found."));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));

        task.setAssignedTo(user);
        repo.save(task);
    }

    public void closeTask(Long taskId, ProjectStatus taskStatus) {
        Task task = repo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task with ID " + taskId + " not found."));
        task.setTaskStatus(taskStatus);
        if (taskStatus == ProjectStatus.COMPLETED || taskStatus == ProjectStatus.DESTROYED) {
            task.setEndDate(LocalDate.now());
        } else if (taskStatus == ProjectStatus.IN_PROGRESS || taskStatus == ProjectStatus.ON_HOLD) {
            task.setEndDate(null);
        }
        repo.save(task);
    }

    public Long countTasksByStatus(ProjectStatus taskStatus) {
        return repo.countByTaskStatus(taskStatus);
    }
}
