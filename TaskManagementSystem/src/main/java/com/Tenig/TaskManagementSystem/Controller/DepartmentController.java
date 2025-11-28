package com.Tenig.TaskManagementSystem.Controller;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentProjectResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.DepartmentUserResponse;
import com.Tenig.TaskManagementSystem.Service.DepartmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/save")
    public ResponseEntity<HttpStatus> saveDepartment(@RequestBody DepartmentRequest request) {
            departmentService.saveDepartment(request);
            return ResponseEntity.ok(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getDepartments() {
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getDepartments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getDepartmentById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HttpStatus> updateDepartment(@PathVariable Long id, @RequestBody DepartmentRequest request) {
        departmentService.updateDepartment(id, request);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @GetMapping("/{id}/users")
    public ResponseEntity<List<DepartmentUserResponse>>getUsers(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getUsers(id));
    }

    @GetMapping("/{id}/projects")
    public ResponseEntity<List<DepartmentProjectResponse>> getProjects(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getProjects(id));
    }
}