package com.spring.service;

import com.spring.model.WishlistItem;
import java.util.List;

public interface WishlistService {
    WishlistItem saveItem(WishlistItem item);
    List<WishlistItem> getItemsByEmail(String email);
    void removeItem(Long id);
    long getWishlistCount(String email); // for count
}
