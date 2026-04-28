package com.example.placement.dto;

import java.time.LocalDate;

public class ApplicationDTO {

    private Long userId;        // ID of the student applying
    private Long jobId;         // ID of the job applied for
    private String resumeLink;  // Link to uploaded resume
    private String status;      // e.g., "Applied", "Shortlisted"
    private LocalDate appliedDate; // Date of application

    public ApplicationDTO() {}

    public ApplicationDTO(Long userId, Long jobId, String resumeLink, String status, LocalDate appliedDate) {
        this.userId = userId;
        this.jobId = jobId;
        this.resumeLink = resumeLink;
        this.status = status;
        this.appliedDate = appliedDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getResumeLink() {
        return resumeLink;
    }

    public void setResumeLink(String resumeLink) {
        this.resumeLink = resumeLink;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }
}