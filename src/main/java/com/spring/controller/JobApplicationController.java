package com.spring.controller;

import com.spring.model.JobApplication;
import com.spring.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;
    
    @GetMapping("/check")
    public ResponseEntity<?> checkIfApplied(@RequestParam Integer jobId, @RequestParam String email) {
        boolean applied = service.hasAlreadyApplied(jobId, email);
        return ResponseEntity.ok(applied);
    }


    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestBody JobApplication application) {
    	System.out.println("=== Incoming Application ===");
    	System.out.println("skills raw: " + application.getSkills());
    	System.out.println("education raw: " + application.getEducation());

    	System.out.println("Skills: " + application.getSkills());
    	System.out.println("Education: " + application.getEducation());

        try {
            JobApplication saved = service.apply(application);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }

    @GetMapping("/jobseeker/{email}")
    public List<JobApplication> getByJobSeeker(@PathVariable String email) {
        return service.getByApplicantEmail(email);
    }

    @GetMapping("/job/{jobId}")
    public List<JobApplication> getByJob(@PathVariable Integer jobId) {
        return service.getByJobId(jobId);
    }

    @GetMapping("/{id}")
    public JobApplication getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Integer id, @RequestParam String status) {
        JobApplication updated = service.changeStatus(id, status);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/statuscount/{email}") //new for application count
    public ResponseEntity<Map<String, Integer>> getStatusCount(@PathVariable String email) {
        Map<String, Integer> counts = service.getStatusCountByEmail(email);
        return ResponseEntity.ok(counts);
    }
    //for total application count
    @GetMapping("/count/{email}")
    public ResponseEntity<Map<String, Integer>> getApplicationCounts(@PathVariable String email) {
        Map<String, Integer> counts = service.getApplicationCountsByEmail(email);
        return ResponseEntity.ok(counts);
    }

//for recruiter dashboard
    @GetMapping("/statuscount/job/{jobId}")
    public ResponseEntity<Map<String, Integer>> getStatusCountByJob(@PathVariable Integer jobId) {
        Map<String, Integer> counts = service.getStatusCountByJobId(jobId);
        return ResponseEntity.ok(counts);
    }
 // For recruiter dashboard: total / last7 / last30 applications per job
    @GetMapping("/count/job/{jobId}")
    public ResponseEntity<Map<String, Integer>> getApplicationCountsByJob(@PathVariable Integer jobId) {
        Map<String, Integer> counts = service.getApplicationCountsByJobId(jobId);
        return ResponseEntity.ok(counts);
    }

}
