package com.sms.dto;

import java.util.List;

public class MatchResponse {

    private Long userId;
    private String userName;
    private String userEmail;

    // What this user can TEACH me
    private List<String> skillsTheyTeachMe;

    // What I can TEACH this user
    private List<String> skillsITeachThem;

    // ---- Getters & Setters ---- //

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public List<String> getSkillsTheyTeachMe() {
        return skillsTheyTeachMe;
    }

    public void setSkillsTheyTeachMe(List<String> skillsTheyTeachMe) {
        this.skillsTheyTeachMe = skillsTheyTeachMe;
    }

    public List<String> getSkillsITeachThem() {
        return skillsITeachThem;
    }

    public void setSkillsITeachThem(List<String> skillsITeachThem) {
        this.skillsITeachThem = skillsITeachThem;
    }
}

