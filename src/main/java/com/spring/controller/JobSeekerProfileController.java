package com.spring.controller;

import com.spring.model.JobSeekerProfile;
import com.spring.service.JobSeekerProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/jobseeker-profile")
@CrossOrigin(origins = "*")
public class JobSeekerProfileController {

    @Autowired
    private JobSeekerProfileService profileService;

    private final String uploadDir = "uploads/photos";

    // ✅ Create profile with optional photo
    @PostMapping("/create")
    public ResponseEntity<?> createProfile(
            @RequestParam String email,
            @RequestParam String fullName,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String bio,
            @RequestParam(required = false) MultipartFile photo
    ) {
        try {
            JobSeekerProfile profile = new JobSeekerProfile();
            profile.setEmail(email);
            profile.setFullName(fullName);
            profile.setPhone(phone);
            profile.setAddress(address);
            profile.setBio(bio);

            if (photo != null && !photo.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
                File dest = Paths.get(uploadDir, fileName).toFile();
                dest.getParentFile().mkdirs();
                photo.transferTo(dest);
                profile.setPhotoUrl("/photos/" + fileName);
            }

            JobSeekerProfile created = profileService.createProfile(profile);
            return ResponseEntity.ok(created);
        } catch (RuntimeException | IOException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Update profile
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProfile(
            @PathVariable Long id,
            @RequestParam String fullName,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String bio,
            @RequestParam(required = false) MultipartFile photo
    ) {
        try {
            JobSeekerProfile profile = profileService.getProfileById(id);
            if (profile == null) throw new RuntimeException("Profile not found");

            profile.setFullName(fullName);
            profile.setPhone(phone);
            profile.setAddress(address);
            profile.setBio(bio);

            if (photo != null && !photo.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();
                File dest = Paths.get(uploadDir, fileName).toFile();
                dest.getParentFile().mkdirs();
                photo.transferTo(dest);
                profile.setPhotoUrl("/photos/" + fileName);
            }

            JobSeekerProfile updated = profileService.updateProfile(id, profile);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException | IOException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Delete profile
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProfile(@PathVariable Long id) {
        try {
            profileService.deleteProfile(id);
            return ResponseEntity.ok("Profile deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Get profile by email
    @GetMapping("/get-by-email")
    public ResponseEntity<?> getProfileByEmail(@RequestParam String email) {
        if (email == null || email.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Email is required");
        }
        JobSeekerProfile profile = profileService.getProfileByEmail(email);
        if (profile == null) {
            return ResponseEntity.badRequest().body("Profile not found");
        }
        return ResponseEntity.ok(profile);
    }

    // ✅ Get all profiles
    @GetMapping("/all")
    public List<JobSeekerProfile> getAllProfiles() {
        return profileService.getAllProfiles();
    }
}
