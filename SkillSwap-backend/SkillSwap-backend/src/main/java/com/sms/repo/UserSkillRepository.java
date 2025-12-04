package com.sms.repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.entity.SkillType;
import com.sms.entity.UserSkill;

public interface UserSkillRepository extends JpaRepository<UserSkill, Long> {

    List<UserSkill> findByUserId(Long userId);

    List<UserSkill> findByUserIdAndType(Long userId, SkillType type);
}