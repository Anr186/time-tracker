package com.example.timetracker.model;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Запись о рабочем времени")
public class TimeRecord {

    @Schema(description = "Уникальный идентификатор", example = "1")
    private Long id;

    @Schema(description = "ID сотрудника", example = "100")
    private Long employeeId;

    @Schema(description = "ID задачи", example = "1")
    private Long taskId;

    @Schema(description = "Время начала работы")
    private LocalDateTime startTime;

    @Schema(description = "Время окончания работы")
    private LocalDateTime endTime;

    @Schema(description = "Описание проделанной работы", example = "Нашел компьютер, создал папку")
    private String description;

    public TimeRecord() {

    }

    public TimeRecord(Long employeeId, Long taskId, LocalDateTime startTime, String description) {
        this.employeeId = employeeId;
        this.taskId = taskId;
        this.startTime = startTime;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "TimeRecord{" + "id=" + id + ", employeeId=" + employeeId + ", taskId=" + taskId + ", startTime=" + startTime + ", endTime=" + endTime + ", description='" + description + '\'' + '}';
    }
}
