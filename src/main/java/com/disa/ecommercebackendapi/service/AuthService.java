package com.disa.ecommercebackendapi.service;

import com.disa.ecommercebackendapi.dto.auth.AuthResponse;
import com.disa.ecommercebackendapi.dto.auth.LoginRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
