package com.example.placement.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getResponse(String message) {

        String msg = message.toLowerCase();

        // Career suggestions
        if (msg.contains("job") || msg.contains("career")) {
            return "Based on current trends, roles like Software Developer, Data Analyst, and AI Engineer are in high demand. Focus on your strengths to choose.";
        }

        // Skills
        if (msg.contains("skills")) {
            return "For placements, focus on Java, DSA, DBMS, SQL, and one frontend technology like React.";
        }

        // Resume
        if (msg.contains("resume")) {
            return "Keep your resume 1 page, include projects, internships, and measurable achievements. Use action words.";
        }

        // Interview
        if (msg.contains("interview")) {
            return "Prepare DSA, revise core subjects, and practice mock interviews. Confidence matters a lot!";
        }

        // Greeting
        if (msg.contains("hi") || msg.contains("hello")) {
            return "Hello! 👋 I'm your AI Career Assistant. Ask me anything about jobs, skills, or interviews.";
        }

        // Default intelligent response
        return "That's a great question! Based on your profile, I recommend focusing on consistent practice and skill development. Can you be more specific?";
    }
}