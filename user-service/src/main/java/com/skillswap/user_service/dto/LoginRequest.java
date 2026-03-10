package com.skillswap.user_service.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String userName;

    private String password;
}
