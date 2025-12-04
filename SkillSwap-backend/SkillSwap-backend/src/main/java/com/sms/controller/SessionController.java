package com.sms.controller;

import com.sms.dto.SessionRequest;
import com.sms.entity.Session;
import com.sms.entity.SessionStatus;
import com.sms.service.SessionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")

public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    // Book a new session
    @PostMapping("/book")
    public Session bookSession(@RequestBody SessionRequest request) {
        return sessionService.bookSession(request);
    }

    // Get all sessions for a user
    @GetMapping("/user/{userId}")
    public List<Session> getUserSessions(@PathVariable Long userId) {
        return sessionService.getSessionsForUser(userId);
    }

    // Update session status (PENDING, CONFIRMED, COMPLETED, CANCELLED)
    @PutMapping("/{id}/status")
    public Session updateStatus(@PathVariable Long id,
                                @RequestParam SessionStatus status) {
        return sessionService.updateStatus(id, status);
    }
}
