package com.example.taskmanager;

import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean TaskService service;

    @Test
    void shouldReturnTasksWithHttp200() throws Exception {
        when(service.all()).thenReturn(List.of(new Task("Learn Testing", "TODO")));
        mockMvc.perform(get("/api/tasks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].title").value("Learn Testing"))
            .andExpect(jsonPath("$[0].status").value("TODO"));
    }

    @Test
    void shouldReturn404WhenDeletingMissingTask() throws Exception {
        doThrow(new TaskNotFoundException(99L)).when(service).delete(99L);
        mockMvc.perform(delete("/api/tasks/99"))
            .andExpect(status().isNotFound());
    }
}
