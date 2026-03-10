package com.skillswap.notificationservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
public class SkillRequestMessage {
    private String toEmail;
    private String username;
    private Long fromUserId;
    private Long toUserId;
    private String skillName;
}
