package com.example.timetracker.controller;

import com.example.timetracker.dto.TimeRecordRequest;
import com.example.timetracker.dto.TimeRecordUpdateRequest;
import com.example.timetracker.model.TimeRecord;
import com.example.timetracker.service.TimeRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/time-records")
@Tag(name = "Time Records", description = "Учёт рабочего времени")
public class TimeRecordController {

    private final TimeRecordService timeRecordService;

    public TimeRecordController(TimeRecordService timeRecordService) {
        this.timeRecordService = timeRecordService;
    }

    @PostMapping
    @Operation(summary = "Начать работу над задачей", description = "Создаёт запись о начале работы")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Запись создана"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации")
    })
    public ResponseEntity<TimeRecord> startWork(@Valid @RequestBody TimeRecordRequest request) {
        TimeRecord record = new TimeRecord();
        record.setEmployeeId(request.employeeId());
        record.setTaskId(request.taskId());
        record.setStartTime(request.startTime());
        record.setDescription(request.description());

        TimeRecord created = timeRecordService.startWork(record);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}/end")
    @Operation(summary = "Завершить работу над задачей")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Работа завершена"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена")
    })
    public ResponseEntity<Void> endWork(
            @Parameter(description = "ID записи времени", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody TimeRecordUpdateRequest request) {

        timeRecordService.endWork(id, request.endTime(), request.description());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить запись времени по ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Запись найдена"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена")
    })
    public ResponseEntity<TimeRecord> getTimeRecord(
            @Parameter(description = "ID записи", example = "1")
            @PathVariable Long id) {
        return timeRecordService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/employee/{employeeId}")
    @Operation(summary = "Получить записи сотрудника за период")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список записей")
    })
    public List<TimeRecord> getEmployeeTimeRecords(
            @Parameter(description = "ID сотрудника", example = "100")
            @PathVariable Long employeeId,
            @Parameter(description = "Начало периода", example = "2026-01-01T00:00:00")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @Parameter(description = "Конец периода", example = "2026-12-31T23:59:59")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {

        return timeRecordService.findByEmployeeAndPeriod(employeeId, from, to);
    }

    @GetMapping("/task/{taskId}")
    @Operation(summary = "Получить все записи по задаче")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список записей")
    })
    public List<TimeRecord> getTaskTimeRecords(
            @Parameter(description = "ID задачи", example = "1")
            @PathVariable Long taskId) {
        return timeRecordService.findByTaskId(taskId);
    }
}