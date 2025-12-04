package com.sms.service;

import com.sms.dto.SessionRequest;
import com.sms.entity.*;
import com.sms.repo.SessionRepository;
import com.sms.repo.SkillRepository;
import com.sms.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final SkillRepository skillRepository;

    public SessionService(SessionRepository sessionRepository,
                          UserRepository userRepository,
                          SkillRepository skillRepository) {
        this.sessionRepository = sessionRepository;
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
    }

    // Book a new session
    public Session bookSession(SessionRequest request) {

        User teacher = userRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found: " + request.getTeacherId()));

        User learner = userRepository.findById(request.getLearnerId())
                .orElseThrow(() -> new RuntimeException("Learner not found: " + request.getLearnerId()));

        Skill skill = skillRepository.findById(request.getSkillId())
                .orElseThrow(() -> new RuntimeException("Skill not found: " + request.getSkillId()));

        // Parse dateTime string to LocalDateTime
        LocalDateTime dateTime = LocalDateTime.parse(request.getDateTime());
        // Format must be: "yyyy-MM-ddTHH:mm:ss"

        Session s = new Session();
        s.setTeacher(teacher);
        s.setLearner(learner);
        s.setSkill(skill);
        s.setDateTime(dateTime);
        s.setStatus(SessionStatus.PENDING);

        return sessionRepository.save(s);
    }

    // All sessions for a given user (as teacher or learner)
    public List<Session> getSessionsForUser(Long userId) {
        return sessionRepository.findByTeacherIdOrLearnerId(userId, userId);
    }

    // Update status of a session
    public Session updateStatus(Long sessionId, SessionStatus status) {
        Session s = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found: " + sessionId));

        s.setStatus(status);
        return sessionRepository.save(s);
    }
}
