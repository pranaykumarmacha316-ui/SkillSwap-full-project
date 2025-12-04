package com.sms.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sms.entity.Session;

public interface SessionRepository extends JpaRepository<Session, Long> {

    // All sessions where the user is either teacher or learner
    List<Session> findByTeacherIdOrLearnerId(Long teacherId, Long learnerId);
}