package com.sms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_skills")
public class UserSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // which user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // which skill	
    @ManyToOne
    @JoinColumn(name = "skill_id")
    private Skill skill;

    // TEACH or LEARN
    @Enumerated(EnumType.STRING)
    private SkillType type;

    // Beginner / Intermediate / Expert (simple String for now)
    private String level;

    // ---- Getters & Setters ---- //

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public SkillType getType() {
        return type;
    }

    public void setType(SkillType type) {
        this.type = type;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
