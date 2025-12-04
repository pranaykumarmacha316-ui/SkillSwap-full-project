package com.sms.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sms.entity.Skill;
import com.sms.entity.SkillType;
import com.sms.entity.User;
import com.sms.entity.UserSkill;
import com.sms.repo.SkillRepository;
import com.sms.repo.UserRepository;
import com.sms.repo.UserSkillRepository;

@Service
public class UserSkillService {

    private final UserSkillRepository userSkillRepository;
    private final UserRepository userRepository;
    private final SkillRepository skillRepository;

    public UserSkillService(UserSkillRepository userSkillRepository,
                            UserRepository userRepository,
                            SkillRepository skillRepository) {
        this.userSkillRepository = userSkillRepository;
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
    }

    public UserSkill addSkillToUser(Long userId, Long skillId, SkillType type, String level) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found: " + skillId));

        UserSkill userSkill = new UserSkill();
        userSkill.setUser(user);
        userSkill.setSkill(skill);
        userSkill.setType(type);
        userSkill.setLevel(level);

        return userSkillRepository.save(userSkill);
    }

    public List<UserSkill> getUserSkills(Long userId) {
        return userSkillRepository.findByUserId(userId);
    }

    public List<UserSkill> getUserSkillsByType(Long userId, SkillType type) {
        return userSkillRepository.findByUserIdAndType(userId, type);
    }
}
