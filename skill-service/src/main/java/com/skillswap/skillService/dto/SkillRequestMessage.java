package com.skillswap.skillService.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SkillRequestMessage {
    private String toEmail;
    private String username;
    private Long fromUserId;
    private Long toUserId;
    private String skillName;
}
