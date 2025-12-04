package com.sms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sms.dto.MatchResponse;
import com.sms.service.MatchService;

@RestController
@RequestMapping("/api/match")

public class MatchController {
 
    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    // Get potential matches for a user
    @GetMapping("/{userId}")
    public List<MatchResponse> getMatches(@PathVariable Long userId) {
        return matchService.findMatchesForUser(userId);
    }
}

