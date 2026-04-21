package com.example.timetracker.controller;

import com.example.timetracker.dto.TaskCreateRequest;
import com.example.timetracker.model.Task;
import com.example.timetracker.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Tasks", description = "Управление задачами")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @Operation(summary = "Создать новую задачу", description = "Создаёт задачу со статусом NEW")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Задача создана", content = @Content(schema = @Schema(implementation = Task.class))),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации")
    })
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskCreateRequest request) {
        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());

        Task created = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить задачу по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Задача найдена"),
            @ApiResponse(responseCode = "404", description = "Задача не найдена")
    })
    public ResponseEntity<Task> getTask(
            @Parameter(description = "ID задачи", example = "1")
            @PathVariable Long id) {
        return taskService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Получить все задачи")
    public List<Task> getAllTasks() {
        return taskService.findAll();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Изменить статус задачи")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Статус обновлён"),
            @ApiResponse(responseCode = "404", description = "Задача не найдена")
    })
    public ResponseEntity<Void> updateStatus(
            @Parameter(description = "ID задачи", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Новый статус", example = "IN_PROGRESS")
            @RequestParam Task.TaskStatus status) {
        taskService.updateStatus(id, status);
        return ResponseEntity.ok().build();
    }
}