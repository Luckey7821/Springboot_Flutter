package com.spring.service;

import java.util.List;

import com.spring.model.Faq;

public interface FaqService {
    List<Faq> getFaqs(String roleType, String category, String keyword);
    void saveFaq(Faq faq);
    Faq getFaq(Long id);
    void deleteFaq(Long id);
}