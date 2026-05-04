package com.disa.ecommercebackendapi.service.impl;

import com.disa.ecommercebackendapi.domain.Cart;
import com.disa.ecommercebackendapi.dto.auth.AuthResponse;
import com.disa.ecommercebackendapi.dto.auth.LoginRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterRequest;
import com.disa.ecommercebackendapi.dto.auth.RegisterResponse;
import com.disa.ecommercebackendapi.exception.BadRequestException;
import com.disa.ecommercebackendapi.exception.NotFoundException;
import com.disa.ecommercebackendapi.mapper.UserMapper;
import com.disa.ecommercebackendapi.repository.UserRepository;
import com.disa.ecommercebackendapi.service.AuthService;
import com.disa.ecommercebackendapi.service.JwtService;
import com.disa.ecommercebackendapi.service.WishListService;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UserMapper mapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final WishListService wishListService;

    @Override
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already in use");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already in use");
        }
        val user = mapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Cart cart = new Cart();
        cart.setUser(user);
        user.setCart(cart);
        RegisterResponse response = mapper.toResponse(userRepository.save(user));
        wishListService.createWishList(user.getId());
        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        val user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new NotFoundException("User not found"));

        val userDetails = User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
                .build();

        val response = new AuthResponse();
        response.setId(user.getId());
        response.setToken(jwtService.generateToken(userDetails));
        return response;
    }
}
