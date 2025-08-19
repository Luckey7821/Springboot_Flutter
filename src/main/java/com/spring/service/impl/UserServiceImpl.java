package com.spring.service.impl;


import com.spring.dao.UserDAO;
import com.spring.model.User;
import com.spring.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDAO userDAO;

    @Override
    public void register(User user) {
        if (userDAO.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        userDAO.save(user);
    }

    @Override
    public User login(String email, String password) {
        return userDAO.findByEmailAndPassword(email, password);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }
    
    @Override
    public User updateUser(Long id, User updatedUser) {
        User existingUser = userDAO.findById(id);
        if (existingUser == null) {
            throw new RuntimeException("User not found");
        }

        existingUser.setFullName(updatedUser.getFullName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhone(updatedUser.getPhone());
        existingUser.setRole(updatedUser.getRole());
        existingUser.setBlocked(updatedUser.isBlocked());

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            existingUser.setPassword(updatedUser.getPassword());
        }

        userDAO.update(existingUser);
        return existingUser;
    }

}