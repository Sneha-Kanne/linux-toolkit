package com.example.taskmanager.service;

import com.example.taskmanager.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository repository;

    @InjectMocks
    TaskService service;

    @Test
    void shouldReturnAllTasks() {
        when(repository.findAll()).thenReturn(
            List.of(new Task("Learn Java", "TODO"))
        );

        assertEquals(1, service.all().size());
    }

    @Test
    void shouldCreateTask() {
        Task task = new Task("Learn Spring", null);
        when(repository.save(any(Task.class))).thenAnswer(i -> i.getArgument(0));

        Task result = service.create(task);

        assertEquals("TODO", result.getStatus());
        assertEquals("Learn Spring", result.getTitle());
        verify(repository).save(task);
    }

    @Test
    void shouldGetTaskById() {
        Task task = new Task("Learn SQL", "TODO");
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        assertEquals("Learn SQL", service.get(1L).getTitle());
    }

    @Test
    void shouldDeleteTask() {
        Task task = new Task("Delete me", "TODO");
        when(repository.findById(1L)).thenReturn(Optional.of(task));

        service.delete(1L);

        verify(repository).delete(task);
    }
}
