package com.example.todo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private LocalDateTime createdAt;

    private boolean completed;

    private LocalDateTime completedAt;   // 完了日時

    private LocalDate deadline;          // 期限日（警告判定に使う）

    public Task() {}

    public Task(Long id, String title, LocalDateTime createdAt, boolean completed) {
        this.id = id;
        this.title = title;
        this.createdAt = createdAt;
        this.completed = completed;
    }

    // ▼ getter
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isCompleted() { return completed; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public LocalDate getDeadline() { return deadline; }

    // ▼ setter
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    // ▼ 完了切り替え時に完了日時も更新
    public void toggleCompleted() {
        this.completed = !this.completed;
        this.completedAt = this.completed ? LocalDateTime.now() : null;
    }
    
    @Transient
    public Long getRemainingDays() {
        if (deadline == null) {
            return null;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), deadline);
    }
}