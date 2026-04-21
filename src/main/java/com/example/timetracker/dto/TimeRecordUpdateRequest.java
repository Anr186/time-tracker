package com.example.timetracker.dto;

import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record TimeRecordUpdateRequest(

        LocalDateTime endTime,

        @Size(max = 500, message = "Описание не может быть длиннее 500 символов")
        String description

) {
}