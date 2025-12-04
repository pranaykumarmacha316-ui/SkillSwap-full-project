package com.sms.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sms.dto.MatchResponse;
import com.sms.entity.Skill;
import com.sms.entity.SkillType;
import com.sms.entity.User;
import com.sms.entity.UserSkill;
import com.sms.repo.UserRepository;
import com.sms.repo.UserSkillRepository;

@Service
public class MatchService {

    private final UserRepository userRepository;
    private final UserSkillRepository userSkillRepository;

    public MatchService(UserRepository userRepository,
                        UserSkillRepository userSkillRepository) {
        this.userRepository = userRepository;
        this.userSkillRepository = userSkillRepository;
    }

    public List<MatchResponse> findMatchesForUser(Long userId) {

        // 1. Current user
        User currentUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        // 2. Current user's TEACH & LEARN skills
        List<UserSkill> myTeachSkills = userSkillRepository.findByUserIdAndType(userId, SkillType.TEACH);
        List<UserSkill> myLearnSkills = userSkillRepository.findByUserIdAndType(userId, SkillType.LEARN);

        // Convert to sets of Skill for easy checking
        Set<Skill> myTeachSkillSet = myTeachSkills.stream()
                .map(UserSkill::getSkill)
                .collect(Collectors.toSet());

        Set<Skill> myLearnSkillSet = myLearnSkills.stream()
                .map(UserSkill::getSkill)
                .collect(Collectors.toSet());

        // 3. All other users
        List<User> allUsers = userRepository.findAll();

        List<MatchResponse> matches = new ArrayList<>();

        for (User other : allUsers) {

            if (other.getId().equals(userId)) {
                continue; // skip myself
            }

            // Other user's teach/learn
            List<UserSkill> otherTeachSkills = userSkillRepository.findByUserIdAndType(other.getId(), SkillType.TEACH);
            List<UserSkill> otherLearnSkills = userSkillRepository.findByUserIdAndType(other.getId(), SkillType.LEARN);

            Set<Skill> otherTeachSkillSet = otherTeachSkills.stream()
                    .map(UserSkill::getSkill)
                    .collect(Collectors.toSet());

            Set<Skill> otherLearnSkillSet = otherLearnSkills.stream()
                    .map(UserSkill::getSkill)
                    .collect(Collectors.toSet());

            // Skills they can teach me = intersection: otherTeach ∩ myLearn
            Set<Skill> theyTeachMe = intersection(otherTeachSkillSet, myLearnSkillSet);

            // Skills I can teach them = intersection: myTeach ∩ otherLearn
            Set<Skill> iTeachThem = intersection(myTeachSkillSet, otherLearnSkillSet);

            if (!theyTeachMe.isEmpty() && !iTeachThem.isEmpty()) {

                MatchResponse response = new MatchResponse();
                response.setUserId(other.getId());
                response.setUserName(other.getName());
                response.setUserEmail(other.getEmail());

                // Map Skill objects → names
                List<String> theyTeachMeNames = theyTeachMe.stream()
                        .map(Skill::getName)
                        .collect(Collectors.toList());

                List<String> iTeachThemNames = iTeachThem.stream()
                        .map(Skill::getName)
                        .collect(Collectors.toList());

                response.setSkillsTheyTeachMe(theyTeachMeNames);
                response.setSkillsITeachThem(iTeachThemNames);

                matches.add(response);
            }
        }

        return matches;
    }

    private Set<Skill> intersection(Set<Skill> set1, Set<Skill> set2) {
        Set<Skill> result = new HashSet<>();
        for (Skill s : set1) {
            if (set2.contains(s)) {
                result.add(s);
            }
        }
        return result;
    }
}

