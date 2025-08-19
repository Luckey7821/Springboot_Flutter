package com.spring.service.impl;

import com.spring.dao.WishlistDAO;
import com.spring.model.WishlistItem;
import com.spring.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistServiceImpl implements WishlistService {

    @Autowired
    private WishlistDAO wishlistDAO;

    @Override
    public WishlistItem saveItem(WishlistItem item) {
        return wishlistDAO.save(item);
    }

    @Override
    public List<WishlistItem> getItemsByEmail(String email) {
        return wishlistDAO.findByEmail(email);
    }

    @Override
    public void removeItem(Long id) {
        wishlistDAO.deleteById(id);
    }
    
    @Override
    public long getWishlistCount(String email) { // for count
        return wishlistDAO.countByEmail(email);
    }
}
