package com.example.todo.controller;

import com.example.todo.model.Task;
import com.example.todo.model.TaskForm;
import com.example.todo.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String index(Model model) {

        List<Task> all = taskService.getAllTasks();

        List<Task> incomplete = all.stream()
                .filter(t -> !t.isCompleted())
                .toList();

        List<Task> complete = all.stream()
                .filter(Task::isCompleted)
                .toList();

        model.addAttribute("incompleteTasks", incomplete);
        model.addAttribute("completeTasks", complete);

        model.addAttribute("completedCount", complete.size());
        model.addAttribute("totalCount", all.size());

        model.addAttribute("taskForm", new TaskForm());

        return "index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute TaskForm taskForm) {
        taskService.addTask(taskForm.getTitle(), taskForm.getDeadline());
        return "redirect:/";
    }
    
    @PostMapping("/tasks")
    public String createTask(@RequestParam String title,
                             @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate deadline) {

        // タイトルが空なら「未設定」
        if (title == null || title.trim().isEmpty()) {
            title = "--未設定--";
        }

        // 期限が空なら null（未設定）
        // deadline は null のままで OK

        Task task = new Task();
        task.setTitle(title);
        task.setDeadline(deadline);
        taskService.save(task);

        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        taskService.toggleCompleted(id);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String delete(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/";
    }

    @PostMapping("/tasks/deleteCompleted")
    public String deleteCompleted() {
        taskService.deleteCompletedTasks();
        return "redirect:/";
    }
    
    @PostMapping("/tasks/{id}/update")
    public String updateTask(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam(required = false) String deadline) {

        // タイトルが空なら補完
        if (title == null || title.trim().isEmpty()) {
            title = "--未設定--";
        }

        // deadline が空文字なら null に変換
        LocalDate deadlineDate = null;
        if (deadline != null && !deadline.trim().isEmpty()) {
            deadlineDate = LocalDate.parse(deadline);
        }

        taskService.updateTask(id, title, deadlineDate);

        return "redirect:/";
    }
}