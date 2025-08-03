package org.example.o13_spring_security_backend.controller;

import lombok.RequiredArgsConstructor;
import org.example.o13_spring_security_backend.dto.ApiResponse;
import org.example.o13_spring_security_backend.dto.AuthDTO;
import org.example.o13_spring_security_backend.dto.RegisterDTO;
import org.example.o13_spring_security_backend.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(
            @RequestBody RegisterDTO registerDTO){
        return ResponseEntity.ok(
                new ApiResponse(
                        200,
                        "User registered successfully",
                        authService.register(registerDTO)
                )
        );
    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody AuthDTO authDTO){
        return ResponseEntity.ok(new ApiResponse(200,
                "OK",authService.authenticate(authDTO)));
    }

}
