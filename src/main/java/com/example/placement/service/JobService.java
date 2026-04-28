package com.example.placement.service;

import com.example.placement.model.Job;
import com.example.placement.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        Optional<Job> job = jobRepository.findById(id);
        return job.orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
    }

    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }
}