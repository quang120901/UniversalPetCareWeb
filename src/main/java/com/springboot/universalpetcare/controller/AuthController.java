package com.springboot.universalpetcare.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.universalpetcare.request.LoginRequest;
import com.springboot.universalpetcare.respone.ApiResponse;
import com.springboot.universalpetcare.security.jwt.JwtUltils;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUltils jwtUltils;
    
    public ResponseEntity<ApiResponse> login(@Valid LoginRequest loginRequest) {
        try {
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
