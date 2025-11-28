package com.Tenig.TaskManagementSystem.Controller;

import com.Tenig.TaskManagementSystem.Entity.dto.TaskRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskResponse;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import com.Tenig.TaskManagementSystem.Service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/save")
    public ResponseEntity<HttpStatus> saveTask(@RequestBody TaskRequest request) {
        taskService.save(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks() {
        return ResponseEntity.ok(taskService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.findById(id));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<HttpStatus> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        taskService.update(id, request);
        return ResponseEntity.ok(HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PostMapping("{taskId}/assignTask/{userId}")
    public ResponseEntity<HttpStatus>assignTask(@PathVariable Long taskId, @PathVariable Long userId){
        taskService.assignTask(taskId,userId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/{taskId}/closeTask/{taskStatus}")
    public ResponseEntity<HttpStatus> closeProject(@PathVariable Long taskId, @PathVariable ProjectStatus taskStatus) {
        taskService.closeTask(taskId, taskStatus);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    @GetMapping("/count/{taskStatus}")
    public ResponseEntity<Long> countTasksByStatus(@PathVariable ProjectStatus taskStatus) {
        Long count = taskService.countTasksByStatus(taskStatus);
        return ResponseEntity.ok(count);
    }


}
