package com.spring.dao;

import java.util.List;

import com.spring.model.ManageUser;

public interface ManageUserDao {
    List<ManageUser> findAll();
    ManageUser findById(Long id);
    ManageUser save(ManageUser user);
    void deleteById(Long id);
}