package com.skillswap.skillService.service.impl;

import com.skillswap.skillService.dto.SkillDTO;
import com.skillswap.skillService.entity.Skill;
import com.skillswap.skillService.repository.SkillRepository;
import com.skillswap.skillService.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    @Override
    public Skill createSkill(Long userId, SkillDTO skillDTO) {
        Skill skill = Skill.builder().name(skillDTO.getName()).description(skillDTO.getDescription()).userId(userId).build();
        return skillRepository.save(skill);
    }

    @Override
    public List<Skill> getSkillsByUserId(Long userId) {
        return skillRepository.findByUserId(userId);
    }

    @Override
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }
}
