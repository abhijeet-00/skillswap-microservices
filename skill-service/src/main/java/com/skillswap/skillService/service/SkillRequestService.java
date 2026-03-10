package com.skillswap.skillService.service;

import com.skillswap.skillService.dto.SkillRequestDto;
import com.skillswap.skillService.entity.SkillRequest;

import java.util.List;

public interface SkillRequestService {
    SkillRequest createSkillRequest(SkillRequestDto skillRequestDto);
    List<SkillRequest> getSentRequests(Long userId);
    List<SkillRequest> getReceivedRequests(Long userId);
    void acceptRequest(Long requestId, Long currentUserId);
    void rejectRequest(Long requestId, Long currentUserId);
}
