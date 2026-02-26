package com.example.todo_app.controller;

import com.example.todo_app.model.Task;
import com.example.todo_app.services.TaskServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
//@RequestMapping("tasks")
public class TaskController {
    @Autowired
    private TaskServices taskServices;

    @GetMapping("")
    public String getTask(Model model){
        List<Task> tasks = taskServices.getAllTasks();
        model.addAttribute("tasks",tasks);    // passing the data in the thymleaf by using model
        return "tasks";   // tasks is a template of thymleaf..file in resources/templates
    }

    @PostMapping("")
    public String createTask(@RequestParam String title){
        taskServices.createTask(title);
        return "redirect:/";
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id){
        taskServices.deleteTask(id);
        return "redirect:/";    // it refreshes the page
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        taskServices.toggleTask(id);
        return "redirect:/";    // it refreshes the page
    }
}
