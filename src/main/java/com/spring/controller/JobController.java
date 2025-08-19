package com.spring.controller;

import com.spring.model.Job;
import com.spring.service.JobService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")  
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // Recruiter posts job - job is created with approved = false by default
    @PostMapping("/post")
    public ResponseEntity<Job> postJob(@RequestBody Job job) {
    	 System.out.println("Received job title: " + job.getTitle());
    	 System.out.println("✅ Received job title: " + job.getTitle());
    	    System.out.println("Full job object: " + job);
        job.setApproved(false); // default false
        Job savedJob = jobService.createJob(job);
        return ResponseEntity.ok(savedJob);
    }
    
 // Get all jobs (for admin - includes approved & unapproved)
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        List<Job> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }


    // Admin approves job
    @PutMapping("/approve/{id}")
    public ResponseEntity<Job> approveJob(@PathVariable Long id) {
        Job approvedJob = jobService.approveJob(id);
        return ResponseEntity.ok(approvedJob);
    }

    // Get all approved jobs (for jobseekers)
    @GetMapping("/approved")
    public ResponseEntity<List<Job>> getApprovedJobs() {
        List<Job> jobs = jobService.getApprovedJobs();
        return ResponseEntity.ok(jobs);
    }

    // Get jobs posted by recruiter (to show in recruiter dashboard)
    @GetMapping("/recruiter/{email}")
    public ResponseEntity<List<Job>> getJobsByRecruiter(@PathVariable String email) {
        List<Job> jobs = jobService.getJobsByRecruiter(email);
        return ResponseEntity.ok(jobs);
    }

    // Delete job by id (could be used to auto delete expired job)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }
    
    // new 3 for job count
    @GetMapping("/recent")
    public ResponseEntity<List<Job>> getRecentJobs() {
        List<Job> jobs = jobService.getRecentJobs();
        return ResponseEntity.ok(jobs);
    }
    @GetMapping("/count/recruiter/{email}")
    public ResponseEntity<Long> getTotalJobsCountByRecruiter(@PathVariable String email) {
        long count = jobService.getTotalJobsCountByRecruiter(email);
        return ResponseEntity.ok(count);
    }
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalJobsCount() {
        long count = jobService.getTotalJobsCount();
        return ResponseEntity.ok(count);
    }

}
