package com.example.timetracker.model;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Задача")
public class Task {

    @Schema(description = "Уникальный идентификатор", example = "1")
    private Long id;

    @Schema(description = "Название задачи", example = "Протестировать новую функцию")
    private String title;

    @Schema(description = "Описание задачи", example = "Добавлена функция удаления пользователей")
    private String description;

    @Schema(description = "Статус задачи", example = "NEW")
    private TaskStatus status;

    @Schema(description = "Дата создания")
    private LocalDateTime createdAt;

    public enum TaskStatus {
        NEW,
        IN_PROGRESS,
        DONE
    }

    public Task() {

    }

    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.status = TaskStatus.NEW;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Task{" + "id=" + id + ", title='" + title + '\'' + ", description='" + description + '\'' + ", status=" + status + ", createdAt=" + createdAt + '}';
    }
}
