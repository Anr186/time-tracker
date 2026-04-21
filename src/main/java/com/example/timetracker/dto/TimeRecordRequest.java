package com.example.timetracker.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record TimeRecordRequest(

        @NotNull(message = "ID сотрудника обязателен")
        @Positive(message = "ID сотрудника должен быть положительным числом")
        Long employeeId,

        @NotNull(message = "ID задачи обязателен")
        @Positive(message = "ID задачи должен быть положительным числом")
        Long taskId,

        LocalDateTime startTime,

        @Size(max = 500, message = "Описание не может быть длиннее 500 символов")
        String description

) {
}