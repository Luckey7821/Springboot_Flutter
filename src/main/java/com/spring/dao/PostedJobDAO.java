package com.spring.dao;

import java.util.List;

import com.spring.model.PostedJob;

public interface PostedJobDAO {
    PostedJob save(PostedJob job);
    List<PostedJob> findAll();
}