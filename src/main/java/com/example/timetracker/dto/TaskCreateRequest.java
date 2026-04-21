package com.example.timetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(

        @NotBlank(message = "Название задачи обязательно")
        @Size(max = 255, message = "Название слишком длинное")
        String title,

        @Size(max = 1000, message = "Описание слишком длинное")
        String description

) {
}