package com.spring.controller;

import com.spring.model.CV;

import com.spring.service.CvService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cvs")
@CrossOrigin(origins = "*")
public class CvController {

    @Autowired
    private CvService cvService;

//    @PostMapping
//    public ResponseEntity<CV> createCv(@RequestBody CV cv) {
//        return ResponseEntity.ok(cvService.createCv(cv));
//    }
    
    @PostMapping
    public ResponseEntity<?> createCv(@RequestBody CV cv) {
        try {
            CV savedCv = cvService.createCv(cv);
            return ResponseEntity.ok(savedCv);
        } catch (Exception e) {
            e.printStackTrace(); // backend console e error dekhbe
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<CV> updateCv(@PathVariable Long id, @RequestBody CV cv) {
        CV updated = cvService.updateCv(id, cv);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCv(@PathVariable Long id) {
        cvService.deleteCv(id);
        return ResponseEntity.ok(Map.of("message", "CV deleted successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CV> getCv(@PathVariable Long id) {
        CV cv = cvService.getCvById(id);
        return cv != null ? ResponseEntity.ok(cv) : ResponseEntity.notFound().build();
    }

    @GetMapping("/user/{email}")
    public ResponseEntity<List<CV>> getCvsByUser(@PathVariable String email) {
        return ResponseEntity.ok(cvService.getCvsByUser(email));
    }

    @GetMapping("/recent/{days}")
    public ResponseEntity<List<CV>> getRecentCvs(@PathVariable int days) {
        return ResponseEntity.ok(cvService.getRecentCvs(days));
    }

    @PostMapping("/{id}/rate")
    public ResponseEntity<CV> rateCv(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        int rating = (int) body.get("rating");
        String recruiterEmail = (String) body.get("recruiterEmail");
        return ResponseEntity.ok(cvService.rateCv(id, rating, recruiterEmail));
    }

    @GetMapping
    public ResponseEntity<List<CV>> getAllCvs() {
        return ResponseEntity.ok(cvService.getAllCvs());
    }
}
