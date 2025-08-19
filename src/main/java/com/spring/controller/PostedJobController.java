package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spring.dao.PostedJobDAO;
import com.spring.model.PostedJob;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/postedjob")
public class PostedJobController {

    @Autowired
    private PostedJobDAO jobDAO;

    @PostMapping
    public PostedJob postJob(@RequestBody PostedJob job) {
        return jobDAO.save(job);
    }

    @GetMapping
    public List<PostedJob> getAllJobs() {
        return jobDAO.findAll();
    }
}