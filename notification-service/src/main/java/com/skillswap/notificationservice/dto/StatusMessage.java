package com.skillswap.notificationservice.dto;

import lombok.Data;

@Data
public class StatusMessage {
    private String toEmail;
    private String subject;
    private String body;
}
