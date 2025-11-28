package com.Tenig.TaskManagementSystem.Entity.mapper;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.UserRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserMapper {


    public UserMapper() {

    }

    public static User toEntity(UserRequest request){
        User user =  new User();
        user.setNationalID(request.getNationalID());
        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setRole(request.getRole());
        return user;

    }
    public static UserResponse toDto(User user){
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setNationalID(user.getNationalID());
        response.setName(user.getName());
        response.setSurname(user.getSurname());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setDepartment(UserDepartmentMapper.toDto(user.getDepartment()));
        response.setRole(user.getRole());
        response.setAssignedProject(UserProjectMapper.toDto(user.getAssignedProject()));
        return response;
    }
}
