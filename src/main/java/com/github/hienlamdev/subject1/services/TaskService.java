package com.github.hienlamdev.subject1.services;

import com.github.hienlamdev.subject1.models.Task;
import com.github.hienlamdev.subject1.models.User;
import com.github.hienlamdev.subject1.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private UserService userService;
    public List<Task> findAllTasks(){
        return taskRepository.findAll();
    }
    public boolean addTask(Task task){
        if(task.getAssignedTo() == null)
            return false;
        User existingUser = userService.findUserById(task.getAssignedTo().getId());
        if(existingUser != null) {
            task.setAssignedTo(existingUser);
            taskRepository.save(task);
            return true;
        }
        return false;
    }
}
