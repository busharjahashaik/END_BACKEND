package com.example.placement.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String location;
    private Double salary;  // <-- change from String to Double

    @ManyToOne
    @JoinColumn(name = "posted_by") // maps to User ID in DB
    private User postedBy;  // <-- change from Long to User

    @Column(name = "company_id")
    private Long companyId;

    @ElementCollection
    private List<String> skills;

    @ManyToOne
    @JoinColumn(name = "company_id", insertable = false, updatable = false)
    private Company company;

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getSalary() {   // <-- updated
        return salary;
    }

    public void setSalary(Double salary) {  // <-- updated
        this.salary = salary;
    }

    public User getPostedBy() {  // <-- updated
        return postedBy;
    }

    public void setPostedBy(User postedBy) {  // <-- updated
        this.postedBy = postedBy;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}