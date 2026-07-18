/*
 * Created by Pavithra
 */

package com.employeemanagement.service;

import com.employeemanagement.dto.request.LoginRequest;
import com.employeemanagement.dto.request.RegisterRequest;
import com.employeemanagement.dto.response.ApiResponse;
import com.employeemanagement.dto.response.JwtResponse;

public interface AuthService {

    JwtResponse login(LoginRequest loginRequest);

    ApiResponse register(RegisterRequest registerRequest);
}