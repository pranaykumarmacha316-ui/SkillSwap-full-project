package com.sms.controller;

import com.sms.entity.Skill;
import com.sms.repo.SkillRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillRepository skillRepository;

    public SkillController(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @GetMapping
    public List<Skill> getAll() {
        return skillRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Skill name is required"));
        }

        if (skillRepository.existsByName(name.trim())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Skill name already exists"));
        }

        Skill skill = new Skill(name.trim());
        Skill saved = skillRepository.save(skill);

        return ResponseEntity.ok(saved);
    }
}
	