package com.skillswap.skillService.controller;

import com.skillswap.skillService.dto.SkillDTO;
import com.skillswap.skillService.entity.Skill;
import com.skillswap.skillService.service.SkillService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/skills")
public class SkillController {

    private final SkillService skillService;

    @PostMapping("/create")
    public ResponseEntity<Skill> createSkill(@RequestParam Long userId, @RequestBody SkillDTO skillDTO) {
        Skill skill = skillService.createSkill(userId, skillDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(skill);
    }

    @GetMapping("/get/{userId}")
    public ResponseEntity<List<Skill>> getSkillsByUserId(@PathVariable Long userId) {
        List<Skill> skillList = skillService.getSkillsByUserId(userId);
        return ResponseEntity.ok(skillList);
    }

    @GetMapping("/get/all")
    public ResponseEntity<List<Skill>> getAllSkills() {
        List<Skill> skillList = skillService.getAllSkills();
        return ResponseEntity.ok(skillList);
    }

}
