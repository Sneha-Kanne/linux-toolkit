package com.example.taskmanager.service;

import com.example.taskmanager.Task;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> all() {
        return repository.findAll();
    }

    public List<Task> byStatus(String status) {
        return repository.findByStatus(status);
    }

    public Task get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task create(Task task) {
        task.setId(null);
        if (task.getStatus() == null || task.getStatus().isBlank()) {
            task.setStatus("TODO");
        }
        return repository.save(task);
    }

    public Task update(Long id, Task updatedTask) {
        Task task = get(id);
        task.setTitle(updatedTask.getTitle());
        task.setStatus(updatedTask.getStatus());
        return repository.save(task);
    }

    public void delete(Long id) {
        repository.delete(get(id));
    }
}
