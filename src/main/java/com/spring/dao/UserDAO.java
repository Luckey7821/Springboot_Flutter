package com.spring.dao;
import java.util.List;


import com.spring.model.User;


public interface UserDAO {
    void save(User user);
    User findByEmailAndPassword(String email, String password);
    boolean existsByEmail(String email);
    List<User> findAll();
    User findById(Long id);          // new
    void update(User user); 
    
}