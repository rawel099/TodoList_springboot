package com.example.todo.service;

import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // ▼ タスク追加
//    public void addTask(String title) {
    public void addTask(String title, LocalDate deadline) {
        Task task = new Task();
        task.setTitle(title);
        task.setCreatedAt(LocalDateTime.now());
        task.setCompleted(false);
        task.setDeadline(deadline);   // ★ 期限を保存
        taskRepository.save(task);
    }

    // ▼ 全タスク取得
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // ▼ 完了切り替え
    public void toggleCompleted(Long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.toggleCompleted();  // 完了日時も自動で入る
        taskRepository.save(task);
    }

    // ▼ 削除
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    
    public void deleteCompletedTasks() {
        List<Task> all = taskRepository.findAll();
        all.stream()
            .filter(Task::isCompleted)
            .forEach(t -> taskRepository.deleteById(t.getId()));
    }
    
    //　▼　更新
    public void updateTask(Long id, String title, LocalDate deadline) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid task ID: " + id));
;
// タイトルが空なら補完
if (title == null || title.trim().isEmpty()) {
    title = "タイトル不明";
}

// deadline は Controller 側で null に変換済み
// ここではそのままセットするだけで OK

        task.setTitle(title);
        task.setDeadline(deadline);
        taskRepository.save(task);
    }

	public void save(Task task) {
		// TODO Auto-generated method stub
		
	}
}