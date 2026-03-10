package com.skillswap.user_service.service.impl;

import com.skillswap.user_service.dto.LoginRequest;
import com.skillswap.user_service.dto.LoginResponse;
import com.skillswap.user_service.dto.RegisterRequest;
import com.skillswap.user_service.dto.UserCreatedMessage;
import com.skillswap.user_service.entity.Role;
import com.skillswap.user_service.entity.User;
import com.skillswap.user_service.repository.UserRepository;
import com.skillswap.user_service.security.JwtUtil;
import com.skillswap.user_service.service.RabbitMQProducer;
import com.skillswap.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil  jwtUtil;
    private final RabbitMQProducer rabbitMQProducer;

    @Override
    public User registerUser(RegisterRequest registerRequest) {
        User user = userRepository.save(User.builder()
                .userName(registerRequest.getUserName())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .email(registerRequest.getEmail())
                .role(Role.USER).build());
        UserCreatedMessage userCreatedMessage = new UserCreatedMessage(user.getUsername(), user.getEmail());
        log.info("Sending User Created Message to MQ {}", userCreatedMessage);
        rabbitMQProducer.sendUserCreatedMessage(userCreatedMessage);
        return user;
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository
                .findByUserName(loginRequest.getUserName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }
        return new LoginResponse(jwtUtil.generateJwtToken(user));
    }

    @Override
    public User findUser(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));
    }
}
