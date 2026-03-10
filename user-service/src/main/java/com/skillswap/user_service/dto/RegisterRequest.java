package com.skillswap.user_service.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String userName;

    private String password;

    private String email;
}
