package com.skillswap.skillService.repository;

import com.skillswap.skillService.entity.SkillRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SkillRequestRepository extends JpaRepository<SkillRequest, Long> {
    List<SkillRequest> findByFromUserId(Long userId);

    List<SkillRequest> findByToUserId(Long userId);

    Optional<SkillRequest> findById(Long id);
}
