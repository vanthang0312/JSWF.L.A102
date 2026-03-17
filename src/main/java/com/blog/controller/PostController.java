package com.blog.controller;

import com.blog.model.Post;
import com.blog.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PostController {

    @Autowired
    private PostService service;

    // LIST
    @GetMapping("/admin/posts")
    public String list(Model model) {
        model.addAttribute("posts", service.getAll());
        return "manage-post";
    }

    // CREATE FORM
    @GetMapping("/admin/create")
    public String createForm(Model model) {
        model.addAttribute("post", new Post());
        return "create-post";
    }

    // SAVE
    @PostMapping("/admin/save")
    public String save(@ModelAttribute Post post) {
        service.save(post);
        return "redirect:/admin/posts";
    }

    // EDIT FORM
    @GetMapping("/admin/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("post", service.getById(id));
        return "create-post";
    }

    // DELETE
    @GetMapping("/admin/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/posts";
    }
}