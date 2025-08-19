package com.spring.controller;

import com.spring.model.WishlistItem;
import com.spring.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/add")
    public ResponseEntity<WishlistItem> addToWishlist(@RequestBody WishlistItem item) {
    	 System.out.println("Received: " + item.getDescription() + ", " + item.getCategory());
        WishlistItem savedItem = wishlistService.saveItem(item);
        return ResponseEntity.ok(savedItem);
    }

    @GetMapping("/{email}")
    public ResponseEntity<List<WishlistItem>> getWishlistByEmail(@PathVariable String email) {
        return ResponseEntity.ok(wishlistService.getItemsByEmail(email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeFromWishlist(@PathVariable Long id) {
        wishlistService.removeItem(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/count/{email}") // for count
    public ResponseEntity<Long> getWishlistCount(@PathVariable String email) {
        return ResponseEntity.ok(wishlistService.getWishlistCount(email));
    }
}
