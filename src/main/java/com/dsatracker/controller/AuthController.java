package com.dsatracker.controller;

import com.dsatracker.dto.LoginRequestDTO;
import com.dsatracker.dto.RegistrationRequestDTO;
import com.dsatracker.model.Role;
import com.dsatracker.model.User;
import com.dsatracker.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @Operation(summary = "Login to the application")
    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(userService.login(request.getUsername(), request.getPassword()));
    }

    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegistrationRequestDTO request) {
        Role role = Role.valueOf(request.getRole().toUpperCase());
        return ResponseEntity.ok(userService.register(request.getUsername(), request.getPassword(), role));
    }
}
