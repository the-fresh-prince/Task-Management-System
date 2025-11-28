package com.Tenig.TaskManagementSystem.Service;

import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.SignUpDto;
import com.Tenig.TaskManagementSystem.Enums.Role;
import com.Tenig.TaskManagementSystem.Repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SignupService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SignupService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseEntity<?> signup(SignUpDto signUpDto) {
        // Check if username exists
        if (userRepository.existsByUsername(signUpDto.getUsername())) {
            return ResponseEntity.badRequest().body("Error: Username is already taken!");
        }

        // Check if email exists
        if (userRepository.existsByEmail(signUpDto.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email is already in use!");
        }

        // Check if national ID exists
        if (userRepository.existsByNationalID(signUpDto.getNationalID())) {
            return ResponseEntity.badRequest().body("Error: National ID is already registered!");
        }

        // Create new user
        User user = new User();
        user.setName(signUpDto.getName());
        user.setSurname(signUpDto.getSurname());
        user.setUsername(signUpDto.getUsername());
        user.setEmail(signUpDto.getEmail());
        user.setNationalID(signUpDto.getNationalID());
        user.setPassword(passwordEncoder.encode(signUpDto.getPassword()));
        user.setRole(Role.USER); // Default role
        user.setDateOfBirth(signUpDto.getDateOfBirth());

        userRepository.save(user);

        return null;
    }
}
