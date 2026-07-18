/*
 * Created by Pavithra
 */

package com.employeemanagement.service.impl;

import com.employeemanagement.dto.request.LoginRequest;
import com.employeemanagement.dto.request.RegisterRequest;
import com.employeemanagement.dto.response.ApiResponse;
import com.employeemanagement.dto.response.JwtResponse;
import com.employeemanagement.entity.User;
import com.employeemanagement.exception.UserAlreadyExistsException;
import com.employeemanagement.repository.UserRepository;
import com.employeemanagement.security.JwtTokenProvider;
import com.employeemanagement.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Override
    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new JwtResponse(jwt, user.getId(), user.getUsername(), user.getEmail(), user.getRole().name());
    }

    @Override
    public ApiResponse register(RegisterRequest registerRequest) {
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new UserAlreadyExistsException("Username is already exists: " + registerRequest.getUsername());
        }

        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new UserAlreadyExistsException("Email is already registered: " + registerRequest.getEmail());
        }

        User.Role userRole = User.Role.ROLE_USER;
        if (registerRequest.getRole() != null && !registerRequest.getRole().trim().isEmpty()) {
            try {
                String roleInput = registerRequest.getRole().trim().toUpperCase();
                if (!roleInput.startsWith("ROLE_")) {
                    roleInput = "ROLE_" + roleInput;
                }
                userRole = User.Role.valueOf(roleInput);
            } catch (IllegalArgumentException e) {
                userRole = User.Role.ROLE_USER;
            }
        }

        User user = User.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(userRole)
                .build();

        userRepository.save(user);

        return new ApiResponse(true, "User registered successfully");
    }
}