package com.spring.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.dao.FaqDAO;
import com.spring.model.Faq;
import com.spring.service.FaqService;

import java.util.List;

@Service
@Transactional
public class FaqServiceImpl implements FaqService {

    @Autowired
    private FaqDAO faqDAO;

    @Override
    public List<Faq> getFaqs(String roleType, String category, String keyword) {
        return faqDAO.getFaqsByRoleAndCategory(roleType, category, keyword);
    }

    @Override
    public void saveFaq(Faq faq) {
        faqDAO.saveFaq(faq);
    }

    @Override
    public Faq getFaq(Long id) {
        return faqDAO.getFaqById(id);
    }

    @Override
    public void deleteFaq(Long id) {
        faqDAO.deleteFaq(id);
    }
}
