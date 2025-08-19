package com.spring.dao;

import java.util.List;

import com.spring.model.Faq;

public interface FaqDAO {
    List<Faq> getAllFaqs();
    List<Faq> getFaqsByRoleAndCategory(String roleType, String category, String keyword);
    void saveFaq(Faq faq);
    Faq getFaqById(Long id);
    void deleteFaq(Long id);
}