package com.example.timetracker.service;

import com.example.timetracker.mapper.TaskMapper;
import com.example.timetracker.model.Task;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createTask_EXPECT_statusSetToNew() {
        Task inputTask = new Task();
        inputTask.setTitle("Test");
        inputTask.setDescription("Desc");

        Task savedTask = new Task();
        savedTask.setId(1L);
        savedTask.setTitle("Test");
        savedTask.setDescription("Desc");
        savedTask.setStatus(Task.TaskStatus.NEW);

        doAnswer(invocation -> {
            Task t = invocation.getArgument(0);
            t.setId(1L);
            return null;
        }).when(taskMapper).insert(any(Task.class));

        when(taskMapper.findById(1L)).thenReturn(Optional.of(savedTask));

        Task result = taskService.createTask(inputTask);

        assertEquals(Task.TaskStatus.NEW, result.getStatus());
        verify(taskMapper, times(1)).insert(any(Task.class));
    }

    @Test
    void createTask_EXPECT_insertCalledOnce() {
        Task inputTask = new Task();
        inputTask.setTitle("Test");

        Task savedTask = new Task();
        savedTask.setId(1L);
        savedTask.setTitle("Test");
        savedTask.setStatus(Task.TaskStatus.NEW);

        doAnswer(invocation -> {
            Task t = invocation.getArgument(0);
            t.setId(1L);
            return null;
        }).when(taskMapper).insert(any(Task.class));

        when(taskMapper.findById(1L)).thenReturn(Optional.of(savedTask));

        taskService.createTask(inputTask);

        verify(taskMapper, times(1)).insert(inputTask);
    }

    @Test
    void findById_whenTaskExists_EXPECT_returnTask() {
        Long id = 1L;
        Task expectedTask = new Task();
        expectedTask.setId(id);
        expectedTask.setTitle("Found");

        when(taskMapper.findById(id)).thenReturn(Optional.of(expectedTask));

        Optional<Task> result = taskService.findById(id);

        assertTrue(result.isPresent());
        assertEquals(id, result.get().getId());
        assertEquals("Found", result.get().getTitle());
    }

    @Test
    void findById_whenTaskNotExists_EXPECT_returnEmpty() {
        Long id = 999L;
        when(taskMapper.findById(id)).thenReturn(Optional.empty());

        Optional<Task> result = taskService.findById(id);

        assertTrue(result.isEmpty());
    }

    @Test
    void updateStatus_EXPECT_mapperCalledWithCorrectParams() {
        Long id = 1L;
        Task.TaskStatus newStatus = Task.TaskStatus.IN_PROGRESS;

        taskService.updateStatus(id, newStatus);

        verify(taskMapper, times(1)).updateStatus(id, newStatus);
    }

    @Test
    void findAll_EXPECT_mapperFindAllCalledOnce() {
        taskService.findAll();

        verify(taskMapper, times(1)).findAll();
    }
}