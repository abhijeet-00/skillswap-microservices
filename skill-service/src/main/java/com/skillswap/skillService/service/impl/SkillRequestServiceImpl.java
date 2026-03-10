package com.skillswap.skillService.service.impl;

import com.skillswap.skillService.dto.SkillRequestDto;
import com.skillswap.skillService.dto.SkillRequestMessage;
import com.skillswap.skillService.dto.StatusMessage;
import com.skillswap.skillService.dto.UserDto;
import com.skillswap.skillService.entity.Skill;
import com.skillswap.skillService.entity.SkillRequest;
import com.skillswap.skillService.entity.SkillRequestStatus;
import com.skillswap.skillService.repository.SkillRepository;
import com.skillswap.skillService.repository.SkillRequestRepository;
import com.skillswap.skillService.service.SkillRequestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SkillRequestServiceImpl implements SkillRequestService {
    private final SkillRequestRepository skillRequestRepository;
    private final SkillRepository skillRepository;
    private final RestTemplate restTemplate;
    private final RabbitTemplate rabbitTemplate;

    @Value("${user.service.url}")
    private String userServiceUri;

    @Override
    public SkillRequest createSkillRequest(SkillRequestDto skillRequestDto) {
        SkillRequest skillRequest = SkillRequest.builder().fromUserId(skillRequestDto.getFromUserId()).toUserId(skillRequestDto.getToUserId()).skillId(skillRequestDto.getSkillId()).requestedAt(LocalDateTime.now()).status(SkillRequestStatus.PENDING).build();
        SkillRequest saved = skillRequestRepository.save(skillRequest);
        Optional<Skill> skill = skillRepository.findById(skillRequestDto.getSkillId());
        String skillName = skill.map(Skill::getName).orElse("Requested Skill");
        String userServiceUrl = userServiceUri + saved.getToUserId();
        ResponseEntity<UserDto> response = restTemplate.getForEntity(userServiceUrl, UserDto.class);
        String toEmail = response.getBody() != null ? response.getBody().getEmail() : null;
        SkillRequestMessage message = SkillRequestMessage.builder().skillName(skillName).fromUserId(saved.getFromUserId()).toUserId(saved.getToUserId()).toEmail(toEmail).username(response.getBody().getUsername()).build();
        rabbitTemplate.convertAndSend("skill.exchange", "skill.requested", message);
        return saved;
    }

    @Override
    public List<SkillRequest> getSentRequests(Long userId) {
        return skillRequestRepository.findByFromUserId(userId);
    }

    @Override
    public List<SkillRequest> getReceivedRequests(Long userId) {
        return skillRequestRepository.findByToUserId(userId);

    }

    @Override
    public void acceptRequest(Long requestId, Long currentUserId) {
        SkillRequest request = skillRequestRepository.findById(requestId).orElseThrow(()-> new RuntimeException("Not Found"));
        if (!request.getToUserId().equals(currentUserId)) {
            throw new RuntimeException("You are not authorized to accept this request");
        }
        request.setStatus(SkillRequestStatus.ACCEPTED);
        skillRequestRepository.save(request);
        sendRequestStatus(request);
    }

    @Override
    public void rejectRequest(Long requestId, Long currentUserId) {
        SkillRequest request = skillRequestRepository.findById(requestId).orElseThrow(()-> new RuntimeException("Not Found"));
        if (!request.getToUserId().equals(currentUserId)) {
            throw new RuntimeException("You are not authorized to reject this request");
        }
        request.setStatus(SkillRequestStatus.REJECTED);
        skillRequestRepository.save(request);
        sendRequestStatus(request);
    }

    private void sendRequestStatus(SkillRequest request) {
        String userServiceUrl = userServiceUri + request.getFromUserId();
        ResponseEntity<UserDto> response = restTemplate.getForEntity(userServiceUrl, UserDto.class);
        String toEmail = response.getBody() != null ? response.getBody().getEmail() : null;
        StatusMessage message = new StatusMessage();
        message.setToEmail(toEmail);
        message.setSubject("Sill Status " + request.getStatus());
        message.setBody("Hi, Your skill request has been " + request.getStatus().name().toLowerCase());
        log.info("Status Message {}", message);
        rabbitTemplate.convertAndSend("status.exchange", "status.routing.key", message);
    }
}
