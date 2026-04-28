package com.example.placement.controller;

import com.example.placement.service.PdfExtractorService;
import com.example.placement.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin
public class ResumeController {

    @Autowired
    private PdfExtractorService pdfExtractorService;

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/upload")
    public Map<String, Object> uploadResume(@RequestParam("file") MultipartFile file) {

        try {
            String text = pdfExtractorService.extractText(file.getInputStream());
            int score = resumeService.calculateScore(text);

            return Map.of(
                "score", score,
                "message", "Resume analyzed successfully"
            );

        } catch (Exception e) {
            return Map.of(
                "score", 0,
                "message", "Error reading resume"
            );
        }
    }
}