package com.Tenig.TaskManagementSystem.Controller;

import com.Tenig.TaskManagementSystem.Entity.dto.*;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import com.Tenig.TaskManagementSystem.Service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping("/save")
    public ResponseEntity<HttpStatus> saveProject(@RequestBody ProjectRequest request) {
        projectService.save(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getProjects() {
        List<ProjectResponse> projects = projectService.getProjects();
        return ResponseEntity.ok(projects);
    }
    @GetMapping("/search")
    public ResponseEntity<List<SearchProjectDto>> searchProjects(@RequestParam("name") String name) {
        List<SearchProjectDto> projects = projectService.searchProjects(name);
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HttpStatus> updateProject(@PathVariable Long id, @RequestBody ProjectRequest request) {
        projectService.update(id, request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/{projectId}/assignTask/{taskId}")
    public ResponseEntity<HttpStatus> assignTask(@PathVariable Long projectId, @PathVariable Long taskId) {
        projectService.assignTask(projectId, taskId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/{projectId}/closeProject/{projectStatus}")
    public ResponseEntity<HttpStatus> closeProject(@PathVariable Long projectId, @PathVariable ProjectStatus projectStatus) {
        projectService.closeProject(projectId, projectStatus);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    @GetMapping("{projectId}/tasks")
    public ResponseEntity<List<ProjectTasksResponse>> getTasksByProjectId(@PathVariable Long projectId) {
        List<ProjectTasksResponse> tasks = projectService.getTasksByProjectId(projectId);
        return ResponseEntity.ok(tasks);
    }
    @GetMapping("/users/{projectId}")
    public ResponseEntity<List<ProjectUsersResponse>> getUsersByProjectId(@PathVariable Long projectId) {
        List<ProjectUsersResponse> users = projectService.getUsersByProjectId(projectId);
        return ResponseEntity.ok(users);
    }


}
