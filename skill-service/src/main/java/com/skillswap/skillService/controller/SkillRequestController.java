package com.skillswap.skillService.controller;

import com.skillswap.skillService.dto.SkillRequestDto;
import com.skillswap.skillService.entity.SkillRequest;
import com.skillswap.skillService.service.SkillRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/skills/request")
public class SkillRequestController {

    private final SkillRequestService skillRequestService;

    @PostMapping("/create")
    public ResponseEntity<SkillRequest> createRequest(@RequestBody SkillRequestDto skillRequestDto) {
        SkillRequest skillRequest = skillRequestService.createSkillRequest(skillRequestDto);
        return new ResponseEntity<>(skillRequest, HttpStatus.CREATED);
    }

    @GetMapping("/sent")
    public ResponseEntity<List<SkillRequest>> sentRequests(@RequestParam Long userId) {
        List<SkillRequest> skillRequests = skillRequestService.getSentRequests(userId);
        return ResponseEntity.ok(skillRequests);
    }

    @GetMapping("/received")
    public ResponseEntity<List<SkillRequest>> receivedRequests(@RequestParam Long userId) {
        List<SkillRequest> skillRequests = skillRequestService.getReceivedRequests(userId);
        return ResponseEntity.ok(skillRequests);
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<String> acceptRequest(@PathVariable Long id, @RequestHeader("X-User-ID") Long currentUserId) {
        skillRequestService.acceptRequest(id, currentUserId);
        return ResponseEntity.ok("Request Accepted");
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<String> rejectRequest(@PathVariable Long id, @RequestHeader("X-User-ID") Long currentUserId) {
        skillRequestService.rejectRequest(id, currentUserId);
        return ResponseEntity.ok("Request Rejected");
    }
}
