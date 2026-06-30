package com.github.hienlamdev.subject1.controllers;

import com.github.hienlamdev.subject1.models.User;
import com.github.hienlamdev.subject1.repositories.UserRepository;
import com.github.hienlamdev.subject1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public ResponseEntity<List<User>> getAll(@RequestParam(value = "search", required = false) String search) {
        List<User> allUsers= userService.findALlUsers();
        if(search != null && !search.trim().isEmpty()){
            String keyword = search.trim().toLowerCase();
            allUsers = allUsers.stream()
                    .filter(u -> u.getUsername().toLowerCase().contains(keyword))
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(allUsers);
    }
}
