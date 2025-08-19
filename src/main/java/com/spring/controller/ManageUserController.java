package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.spring.dao.ManageUserDao;
import com.spring.model.ManageUser;

import java.util.List;

@RestController
@RequestMapping("/api/manageusers")
@CrossOrigin(origins = "http://localhost:4200")
public class ManageUserController {

    @Autowired
    private ManageUserDao userDao;

    @GetMapping
    public List<ManageUser> getAllUsers() {
        return userDao.findAll();
    }

    @PutMapping("/{id}/status")
    public ManageUser toggleStatus(@PathVariable Long id) {
        ManageUser user = userDao.findById(id);
        if (user != null) {
            user.setStatus(user.getStatus().equals("Active") ? "Blocked" : "Active");
            return userDao.save(user);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userDao.deleteById(id);
    }
}