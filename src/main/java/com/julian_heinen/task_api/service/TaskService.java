package com.julian_heinen.task_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.julian_heinen.task_api.model.Task;
import com.julian_heinen.task_api.repository.TaskRepository;

@Service // Business-Logik-Schicht, @Service ist standarmäßig transactional
public class TaskService {
    private final TaskRepository repository;

    // Konstruktor-Injektion des Repositories
    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task createTask(Task task) {
        if (task.getTitle() == null || task.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        return repository.save(task);
    }

    // Optional, da die Task möglicherweise nicht existiert, vermeidet
    // NullPointerException
    public Optional<Task> getTaskById(Long id) {
        return repository.findById(id);
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }

    public Task updateTask(Long id, Task updatedTask) {
        return repository.findById(id).map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            return repository.save(task);
        }).orElseThrow(() -> new IllegalArgumentException("Task not found with id: " + id));
    }
}
