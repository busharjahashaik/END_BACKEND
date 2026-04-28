package com.example.placement.controller;

import com.example.placement.model.Job;
import com.example.placement.model.User;
import com.example.placement.repository.JobRepository;
import com.example.placement.repository.UserRepository;
import com.example.placement.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CompanyRepository companyRepository;

    // DTO for Job request
    public static class JobRequest {
        public Long companyId;
        public String title;
        public String description;
        public String location;
        public String salary; // keep as String to handle invalid input
        public Long postedByUserId;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJob(@RequestBody JobRequest jobRequest) {
        // Check company exists
        if (!companyRepository.existsById(jobRequest.companyId)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid company ID");
        }

        // Check user exists
        User user = userRepository.findById(jobRequest.postedByUserId).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid postedByUserId");
        }

        // Validate salary
        Double salaryValue = null;
        if (jobRequest.salary != null && !jobRequest.salary.isBlank()) {
            try {
                salaryValue = Double.parseDouble(jobRequest.salary);
            } catch (NumberFormatException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Invalid salary. Must be a numeric value.");
            }
        }

        // Create Job
        Job job = new Job();
        job.setTitle(jobRequest.title);
        job.setDescription(jobRequest.description);
        job.setLocation(jobRequest.location);
        job.setSalary(salaryValue); // set as Double
        job.setCompanyId(jobRequest.companyId);
        job.setPostedBy(user); // assuming Job.postedBy is of type User

        jobRepository.save(job);

        return ResponseEntity.ok("Job added successfully");
    }

    // You can add other endpoints here
}