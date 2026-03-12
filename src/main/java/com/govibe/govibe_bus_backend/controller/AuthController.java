package com.govibe.govibe_bus_backend.controller;

import com.govibe.govibe_bus_backend.dto.LoginRequest;
import com.govibe.govibe_bus_backend.dto.LoginResponse;
import com.govibe.govibe_bus_backend.model.User;
import com.govibe.govibe_bus_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user){
        User registerUser = userService.register(user);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registerUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        User user = userService.login(loginRequest);
        LoginResponse loginResponse = new
                LoginResponse(user.getUserId(), user.getUserName(), user.getUserEmail());
        return ResponseEntity.status(HttpStatus.OK)
                .body(loginResponse);
    }

}
