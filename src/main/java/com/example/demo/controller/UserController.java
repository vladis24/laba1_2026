package com.example.demo.controller;

import com.example.demo.entity.UserProfile;
import com.example.demo.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserProfileService userService; // Тепер змінна називається userService

    @GetMapping
    public List<UserProfile> getAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserProfile getById(@PathVariable String id) {
        return userService.findById(id);
    }

    @PostMapping
    public UserProfile create(@RequestBody UserProfile user) {
        // Тепер ця назва збігається з назвою в 13-му рядку
        return userService.save(user);
    }
}