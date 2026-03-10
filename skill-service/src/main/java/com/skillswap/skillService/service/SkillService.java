package com.skillswap.skillService.service;

import com.skillswap.skillService.dto.SkillDTO;
import com.skillswap.skillService.entity.Skill;

import java.util.List;

public interface SkillService {

    Skill createSkill(Long userId, SkillDTO skillDTO);
    List<Skill> getSkillsByUserId(Long userId);
    List<Skill> getAllSkills();
}
