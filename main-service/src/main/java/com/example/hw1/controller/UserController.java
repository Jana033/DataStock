package com.example.hw1.controller;

import com.example.hw1.dto.LoginRequest;
import com.example.hw1.dto.UserRequest;
import com.example.hw1.exception.InvalidUsernameException;
import com.example.hw1.repository.UserRepository;
import com.example.hw1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<String> registerNewUser(@RequestBody UserRequest userRequest)
    {
        try {
            userService.registerNewUser(
                    userRequest.firstName,
                    userRequest.lastName,
                    userRequest.username,
                    userRequest.password,
                    userRequest.userRole
            );
        }
        catch(InvalidUsernameException exception)
        {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest)
    {
        try {
            String jwt=userService.login(loginRequest.username, loginRequest.password);
            return ResponseEntity.ok(jwt);
        }
        catch (Exception exception)
        {
            return ResponseEntity.badRequest().body(exception.getMessage());
        }
    }
}
