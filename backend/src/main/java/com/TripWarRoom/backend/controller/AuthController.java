
package com.TripWarRoom.backend.controller;

import com.TripWarRoom.backend.dto.AuthResponse;
import com.TripWarRoom.backend.dto.LoginRequest;
import com.TripWarRoom.backend.dto.RegisterRequest;
import com.TripWarRoom.backend.service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // User registration API
    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    // User login API
    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
