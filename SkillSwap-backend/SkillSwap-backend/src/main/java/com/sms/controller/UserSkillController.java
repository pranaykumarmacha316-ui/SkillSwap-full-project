package com.sms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sms.entity.SkillType;
import com.sms.entity.UserSkill;
import com.sms.service.UserSkillService;

@RestController
@RequestMapping("/api/user-skills")

public class UserSkillController {

    private final UserSkillService userSkillService;

    public UserSkillController(UserSkillService userSkillService) {
        this.userSkillService = userSkillService;
    }

    // Add skill to user
    @PostMapping("/add")
    public UserSkill addSkillToUser(
            @RequestParam Long userId,
            @RequestParam Long skillId,
            @RequestParam SkillType type,
            @RequestParam String level
    ) {
        return userSkillService.addSkillToUser(userId, skillId, type, level);
    }

    // Get all skills of a user
    @GetMapping("/{userId}")
    public List<UserSkill> getUserSkills(@PathVariable Long userId) {
        return userSkillService.getUserSkills(userId);
    }

    // Get user's skills by type (TEACH / LEARN)
    @GetMapping("/{userId}/type/{type}")
    public List<UserSkill> getUserSkillsByType(@PathVariable Long userId,
                                               @PathVariable SkillType type) {
        return userSkillService.getUserSkillsByType(userId, type);
    }
}
