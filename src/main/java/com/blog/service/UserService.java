package com.blog.service;

import com.blog.model.User;
import com.blog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public boolean login(String username, String password) {
        User user = repo.findById(username).orElse(null);
        return user != null && user.getPassword().equals(password);
    }
}