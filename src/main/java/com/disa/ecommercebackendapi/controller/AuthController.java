package com.disa.ecommercebackendapi.controller;

import com.disa.ecommercebackendapi.dto.auth.AuthResponse;
import com.disa.ecommercebackendapi.dto.auth.LoginRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterResponse;
import com.disa.ecommercebackendapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(@RequestBody @Valid RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
}
