package com.sms.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Teacher user
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private User teacher;

    // Learner user
    @ManyToOne
    @JoinColumn(name = "learner_id")
    private User learner;

    // Skill for this session
    @ManyToOne
    @JoinColumn(name = "skill_id")
    private Skill skill;

    // Date and time of session
    private LocalDateTime dateTime;

    @Enumerated(EnumType.STRING)
    private SessionStatus status;

    // ---- Getters & Setters ---- //

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getTeacher() {
        return teacher;
    }

    public void setTeacher(User teacher) {
        this.teacher = teacher;
    }

    public User getLearner() {
        return learner;
    }

    public void setLearner(User learner) {
        this.learner = learner;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public void setStatus(SessionStatus status) {
        this.status = status;
    }
}
