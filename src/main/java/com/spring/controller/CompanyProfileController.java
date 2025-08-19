package com.spring.controller;

import com.spring.model.CompanyProfile;
import com.spring.service.CompanyProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company-profiles")
@CrossOrigin(origins = "http://localhost:4200")
public class CompanyProfileController {

    @Autowired
    private CompanyProfileService service;

    @PostMapping
    public CompanyProfile create(@RequestBody CompanyProfile profile) {
        return service.create(profile);
    }

    @PutMapping("/{id}")
    public CompanyProfile update(@PathVariable Long id, @RequestBody CompanyProfile profile) {
        return service.update(id, profile);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/email/{email}")
    public CompanyProfile getByEmail(@PathVariable String email) {
        return service.getByEmail(email);
    }

    @GetMapping
    public List<CompanyProfile> getAll() {
        return service.getAll();
    }
}
