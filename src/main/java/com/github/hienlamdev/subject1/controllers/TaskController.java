package com.github.hienlamdev.subject1.controllers;

import com.github.hienlamdev.subject1.models.Task;
import com.github.hienlamdev.subject1.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @PostMapping
    public ResponseEntity<String> createTask(@RequestBody Task newTask){
        boolean isCreated = taskService.addTask(newTask);
        if (isCreated) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Task created successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to create Task: Assigned User does not exist.");
        }
    }
}
