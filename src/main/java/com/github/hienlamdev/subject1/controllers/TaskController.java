package com.github.hienlamdev.subject1.controllers;

import com.github.hienlamdev.subject1.models.Task;
import com.github.hienlamdev.subject1.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;
    @GetMapping
    public ResponseEntity<List<Task>> getAll(@RequestParam(value = "search", required = false) String search) {
        List<Task> allTasks = taskService.findAllTasks();
        if(search != null && !search.trim().isEmpty()){
            String keyword = search.trim().toLowerCase();
            allTasks = allTasks.stream()
                    .filter(t -> t.getTitle().trim().toLowerCase().contains(keyword))
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(allTasks);
    }
}
