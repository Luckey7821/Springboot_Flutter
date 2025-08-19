package com.spring.controller;

import com.spring.model.Company;
import com.spring.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/company")
@CrossOrigin(origins = "*")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping("/create")
    public ResponseEntity<?> createCompany(@RequestBody Company company, @RequestParam String ownerEmail) {
        if(companyService.getCompanyByOwnerEmail(ownerEmail) != null)
            return ResponseEntity.badRequest().body(Map.of("error", "Company already exists for this email"));
        company.setOwnerEmail(ownerEmail);
        companyService.createCompany(company);
        return ResponseEntity.ok(company);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCompany(@PathVariable Long id, @RequestBody Company company, @RequestParam String ownerEmail) {
        Company updated = companyService.updateCompany(id, company, ownerEmail);
        if(updated == null)
            return ResponseEntity.status(403).body(Map.of("error", "Access denied"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable Long id, @RequestParam String ownerEmail) {
        companyService.deleteCompany(id, ownerEmail);
        return ResponseEntity.ok(Map.of("message","Deleted successfully"));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Company>> getAllCompanies() { return ResponseEntity.ok(companyService.getAllCompanies()); }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCompany(@PathVariable Long id) {
        Company company = companyService.getCompany(id);
        if(company == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(company);
    }

    @PostMapping("/rate/{id}")
    public ResponseEntity<?> rateCompany(@PathVariable Long id, @RequestParam double stars) {
        if(stars < 1 || stars > 5) return ResponseEntity.badRequest().body(Map.of("error","Stars must be 1-5"));
        companyService.rateCompany(id, stars );
        return ResponseEntity.ok(Map.of("message","Rated successfully"));
    }
    
    @GetMapping("/totalRating/{id}")
    public ResponseEntity<?> getTotalRating(@PathVariable Long id) {
        Company company = companyService.getCompany(id);
        if (company == null) return ResponseEntity.notFound().build();

        Map<String, Object> response = Map.of(
            "totalRating", company.getTotalRating(),
            "totalVotes", company.getTotalVotes()
        );

        return ResponseEntity.ok(response);
    }

}
