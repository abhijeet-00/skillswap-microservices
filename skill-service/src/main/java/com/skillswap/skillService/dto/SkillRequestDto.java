package com.skillswap.skillService.dto;

import lombok.Data;

@Data
public class
SkillRequestDto {
    private Long fromUserId;
    private Long toUserId;
    private Long skillId;
}
