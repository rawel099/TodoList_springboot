package com.example.todo.model;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class TaskForm {

    @NotBlank(message = "Task cannot be empty.")
    private String title;
    
    private LocalDate deadline;  // タスク期限を追加

    // getter / setter
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

}