package com.example.timetracker.service;

import com.example.timetracker.exception.ResourceNotFoundException;
import com.example.timetracker.mapper.TaskMapper;
import com.example.timetracker.model.Task;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public Task createTask(Task task) {
        task.setStatus(Task.TaskStatus.NEW);
        taskMapper.insert(task);
        return taskMapper.findById(task.getId()).orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + task.getId()));
    }

    public Optional<Task> findById(Long id) {
        return taskMapper.findById(id);
    }

    public List<Task> findAll() {
        return taskMapper.findAll();
    }

    public void updateStatus(Long id, Task.TaskStatus status) {
        taskMapper.updateStatus(id, status);
    }
}