package com.example.placement.repository;

import com.example.placement.model.Job;
import com.example.placement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    // Query by User object instead of Long
    List<Job> findByPostedBy(User postedBy);

    // Query by company ID stays the same
    List<Job> findByCompanyId(Long companyId);
}