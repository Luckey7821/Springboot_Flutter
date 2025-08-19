package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spring.model.Faq;
import com.spring.service.FaqService;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/faqs")
public class FaqController {

    @Autowired
    private FaqService faqService;

    @GetMapping
    public List<Faq> getAllFaqs(@RequestParam(required = false) String roleType,
                                @RequestParam(required = false) String category,
                                @RequestParam(required = false) String keyword) {
        return faqService.getFaqs(roleType, category, keyword);
    }

    @PostMapping
    public void createFaq(@RequestBody Faq faq) {
        faqService.saveFaq(faq);
    }

    @GetMapping("/{id}")
    public Faq getFaqById(@PathVariable Long id) {
        return faqService.getFaq(id);
    }

    @DeleteMapping("/{id}")
    public void deleteFaq(@PathVariable Long id) {
        faqService.deleteFaq(id);
    }
}