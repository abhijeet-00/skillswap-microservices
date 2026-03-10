package com.skillswap.user_service.service;

import com.skillswap.user_service.dto.LoginRequest;
import com.skillswap.user_service.dto.LoginResponse;
import com.skillswap.user_service.dto.RegisterRequest;
import com.skillswap.user_service.entity.User;

public interface UserService {
    User registerUser(RegisterRequest registerRequest);

    LoginResponse login(LoginRequest loginRequest);

    User findUser(Long userId);
}
