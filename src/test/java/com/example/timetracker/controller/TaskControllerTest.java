package com.example.timetracker.controller;

import com.example.timetracker.dto.TaskCreateRequest;
import com.example.timetracker.model.Task;
import com.example.timetracker.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTask_withValidRequest_EXPECT_statusCreated() throws Exception {
        TaskCreateRequest request = new TaskCreateRequest("Test Task", "Test Description");

        Task createdTask = new Task();
        createdTask.setId(1L);
        createdTask.setTitle("Test Task");
        createdTask.setDescription("Test Description");
        createdTask.setStatus(Task.TaskStatus.NEW);

        when(taskService.createTask(any(Task.class))).thenReturn(createdTask);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Test Task"))
                .andExpect(jsonPath("$.status").value("NEW"));
    }

    @Test
    void createTask_withEmptyTitle_EXPECT_statusBadRequest() throws Exception {
        TaskCreateRequest request = new TaskCreateRequest("", "Desc");

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getTask_whenTaskExists_EXPECT_statusOk() throws Exception {
        Long id = 1L;
        Task task = new Task();
        task.setId(id);
        task.setTitle("Found");
        task.setStatus(Task.TaskStatus.NEW);

        when(taskService.findById(id)).thenReturn(Optional.of(task));

        mockMvc.perform(get("/api/tasks/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Found"));
    }

    @Test
    void getTask_whenTaskNotExists_EXPECT_statusNotFound() throws Exception {
        Long id = 999L;
        when(taskService.findById(id)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tasks/{id}", id))
                .andExpect(status().isNotFound());
    }
}