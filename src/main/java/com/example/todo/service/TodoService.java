package com.example.todo.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.concurrent.atomic.AtomicLong;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import com.example.todo.model.Task;

@Service
public class TodoService {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Task> findAllOrdered() {
        return tasks.stream()
                .sorted(Comparator
                        .comparing(Task::isCompleted)
                        .thenComparing(Task::getCreatedAt))
                .collect(Collectors.toList());
    }

    public void addTask(String title) {
        tasks.add(new Task(
                idGenerator.getAndIncrement(),
                title,
                LocalDateTime.now(),
                false
        ));
    }

    public void toggle(Long id) {
        tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(Task::toggleCompleted);
    }

    public void delete(Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
    }

    public long countCompleted() {
        return tasks.stream().filter(Task::isCompleted).count();
    }

    public long countAll() {
        return tasks.size();
    }
}