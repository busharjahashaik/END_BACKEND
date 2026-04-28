package com.example.placement.controller;

import com.example.placement.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/recommend")
@CrossOrigin
public class RecommendationController {

    @Autowired
    private RecommendationService service;

    @PostMapping
    public List<Map<String, String>> recommend(@RequestBody Map<String, String> payload) {
        String resumeText = payload.get("resumeText");
        return service.recommendJobs(resumeText);
    }
}