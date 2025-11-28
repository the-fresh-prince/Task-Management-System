package com.Tenig.TaskManagementSystem.Controller;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.JwtAuthResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.LoginDto;
import com.Tenig.TaskManagementSystem.Entity.dto.SignUpDto;
import com.Tenig.TaskManagementSystem.Enums.Role;
import com.Tenig.TaskManagementSystem.Repository.UserRepository;
import com.Tenig.TaskManagementSystem.Service.JwtService;
import com.Tenig.TaskManagementSystem.Service.SignInService;
import com.Tenig.TaskManagementSystem.Service.SignupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final SignupService signupService;
    private final SignInService signInService;

    public AuthController( UserRepository userRepository,
                            SignupService signupService, SignInService signInService) {
        this.signupService = signupService;
        this.signInService = signInService;
    }

    @PostMapping("/signin")
    public ResponseEntity<JwtAuthResponse> authenticateUser(@RequestBody LoginDto loginDto) {
        return ResponseEntity.ok(signInService.signin(loginDto));
    }

    @PostMapping("/AdminSignup")
    public ResponseEntity<HttpStatus> registerUser(@RequestBody SignUpDto signUpDto) {
        signupService.signup(signUpDto);
        return ResponseEntity.ok(HttpStatus.CREATED);
    }
}
