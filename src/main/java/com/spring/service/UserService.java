package com.spring.service;

import java.util.List;

import com.spring.model.User;

public interface UserService {
    void register(User user);
    User login(String email, String password);
    List<User> getAllUsers();
    User updateUser(Long id, User updatedUser); 
}