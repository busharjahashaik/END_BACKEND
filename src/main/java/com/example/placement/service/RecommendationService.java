package com.example.placement.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationService {

    public List<Map<String, String>> recommendJobs(String resumeText) {
        List<Map<String, String>> jobs = new ArrayList<>();

        resumeText = resumeText.toLowerCase();

        if (resumeText.contains("java")) {
            jobs.add(Map.of(
                "title", "Java Developer",
                "company", "Infosys",
                "location", "Hyderabad"
            ));
        }

        if (resumeText.contains("react")) {
            jobs.add(Map.of(
                "title", "Frontend Developer",
                "company", "TCS",
                "location", "Bangalore"
            ));
        }

        if (resumeText.contains("python")) {
            jobs.add(Map.of(
                "title", "AI Engineer",
                "company", "Wipro",
                "location", "Chennai"
            ));
        }

        return jobs;
    }
}