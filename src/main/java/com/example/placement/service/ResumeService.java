package com.example.placement.service;

import org.springframework.stereotype.Service;

@Service
public class ResumeService {

    public int calculateScore(String text) {
        if (text == null) return 0;

        text = text.toLowerCase();
        int score = 0;

        // Skills
        if (text.contains("java")) score += 15;
        if (text.contains("python")) score += 15;
        if (text.contains("react")) score += 15;
        if (text.contains("spring")) score += 10;

        // Projects
        if (text.contains("project")) score += 20;

        // Internship
        if (text.contains("internship")) score += 15;

        // Resume structure
        if (text.contains("education")) score += 5;
        if (text.contains("experience")) score += 5;

        return Math.min(score, 100);
    }
}