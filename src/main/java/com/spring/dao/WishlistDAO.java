package com.spring.dao;

import com.spring.model.WishlistItem;
import java.util.List;

public interface WishlistDAO {
    WishlistItem save(WishlistItem item);
    List<WishlistItem> findByEmail(String email);
    void deleteById(Long id);
    long countByEmail(String email); //cout er jonno
}
