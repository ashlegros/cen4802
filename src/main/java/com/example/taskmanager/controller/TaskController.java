package com.example.taskmanager.controller;

import org.springframework.ui.Model;
import com.example.taskmanager.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class TaskController {
    private static final Logger log = LoggerFactory.getLogger("tasks");
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("remainingTasks", taskService.getRemainingTasks());
        return "index";
    }

    @PostMapping("/tasks")
    public String addTask(@RequestParam("title") String title, @RequestParam("priority") String priority) {

        try {
            taskService.addTask(title, priority);
        }
        catch (IllegalArgumentException e) {
            log.error(e.getMessage());
        }

        return "redirect:/";
    }

    @PostMapping("/task/{id}/complete")
    public String completeTask(@PathVariable("id") int id) {
        taskService.updateTaskCompletionStatus(id);
        return "redirect:/";
    }

    @PostMapping("/task/{id}/delete")
    public String deleteTask(@PathVariable("id") int id) {
        taskService.deleteTask(id);
        return "redirect:/";
    }
}
