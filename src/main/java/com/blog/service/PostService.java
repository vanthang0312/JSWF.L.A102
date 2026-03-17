package com.blog.service;

import com.blog.model.Post;
import java.util.List;

public interface PostService {
    List<Post> findAll();
    Post findById(Long id);
    void delete(Long id);
    void save(Post post);

}