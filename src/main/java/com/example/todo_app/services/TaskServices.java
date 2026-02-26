package com.example.todo_app.services;

import com.example.todo_app.model.Task;
import com.example.todo_app.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.Collections;
import java.util.List;

@Service
public class TaskServices {
    @Autowired
    private TaskRepo repo;

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
         repo.save(task);
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    public void toggleTask(Long id) {
        Task task = repo.findById(id)
                .orElseThrow( () -> new IllegalArgumentException("Invalid task id"));
                task.setCompleted(!task.isCompleted());
                repo.save(task);
    }
}
