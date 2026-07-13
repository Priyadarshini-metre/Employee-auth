package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.example.entity.User;
import com.example.service.UserService;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {

        userService.registerUser(user);

        return ResponseEntity.ok("User Registered Successfully");

    }
    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {

    User user = userService.loginUser(request.getUsername());

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
        return ResponseEntity.badRequest().body("Invalid Username or Password");
    }

    String token = jwtService.generateToken(user.getUsername());

    return ResponseEntity.ok(new LoginResponse(token));

}

}