package com.Tenig.TaskManagementSystem.Controller;

import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.*;
import com.Tenig.TaskManagementSystem.Service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/save")
    public ResponseEntity<UserResponse> registerUser(@RequestBody UserRequest request) {
        return new ResponseEntity<>(userService.saveUser(request),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam(value = "pageNo", required = false) Integer pageNo,
                                      @RequestParam(value = "pageSize", required = false) Integer pageSize) {

        if (pageNo != null && pageSize != null) {
            return new ResponseEntity<>(userService.getUsers(pageNo, pageSize), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<SearchUserDTO>> searchUsers(@RequestParam("name") String name) {
        return ResponseEntity.ok(userService.searchUsers(name));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
        return new ResponseEntity<>(userService.getUserById(id),HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HttpStatus>updateUser(@PathVariable Long id, @RequestBody UserRequest request){
        userService.updateUser(id,request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus>deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("{userId}/assignProject/{projectId}")
    public ResponseEntity<HttpStatus>assignProject(@PathVariable Long userId, @PathVariable Long projectId){
        userService.assignProject(userId,projectId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("{userId}/tasks")
    public ResponseEntity<List<UserTasksResponse>> getUserTasks(@PathVariable Long userId){
        return new ResponseEntity<>(userService.getUserTasks(userId),HttpStatus.OK);
    }
    @GetMapping("/{id}/projects")
    public ResponseEntity<DepartmentProjectResponse> getProjects(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getProjects(id));
    }

}
