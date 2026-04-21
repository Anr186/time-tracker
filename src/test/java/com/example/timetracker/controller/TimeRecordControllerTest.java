package com.example.timetracker.controller;

import com.example.timetracker.dto.TimeRecordRequest;
import com.example.timetracker.dto.TimeRecordUpdateRequest;
import com.example.timetracker.model.TimeRecord;
import com.example.timetracker.service.TimeRecordService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TimeRecordController.class)
class TimeRecordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TimeRecordService timeRecordService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void startWork_withValidRequest_EXPECT_statusCreated() throws Exception {
        TimeRecordRequest request = new TimeRecordRequest(100L, 1L, null, "Working");

        TimeRecord createdRecord = new TimeRecord();
        createdRecord.setId(1L);
        createdRecord.setEmployeeId(100L);
        createdRecord.setTaskId(1L);
        createdRecord.setDescription("Working");

        when(timeRecordService.startWork(any(TimeRecord.class))).thenReturn(createdRecord);

        mockMvc.perform(post("/api/time-records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.employeeId").value(100))
                .andExpect(jsonPath("$.taskId").value(1));
    }

    @Test
    void startWork_withoutEmployeeId_EXPECT_statusBadRequest() throws Exception {
        TimeRecordRequest request = new TimeRecordRequest(null, 1L, null, null);

        mockMvc.perform(post("/api/time-records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void startWork_withoutTaskId_EXPECT_statusBadRequest() throws Exception {
        TimeRecordRequest request = new TimeRecordRequest(100L, null, null, null);

        mockMvc.perform(post("/api/time-records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void startWork_withNegativeEmployeeId_EXPECT_statusBadRequest() throws Exception {
        TimeRecordRequest request = new TimeRecordRequest(-1L, 1L, null, null);

        mockMvc.perform(post("/api/time-records").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void endWork_withValidRequest_EXPECT_statusOk() throws Exception {
        Long id = 1L;
        TimeRecordUpdateRequest request = new TimeRecordUpdateRequest(null, "Completed");

        mockMvc.perform(put("/api/time-records/{id}/end", id).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(timeRecordService).endWork(eq(id), any(), eq("Completed"));
    }

    @Test
    void endWork_withoutDescription_EXPECT_statusOk() throws Exception {
        Long id = 1L;
        TimeRecordUpdateRequest request = new TimeRecordUpdateRequest(null, null);

        mockMvc.perform(put("/api/time-records/{id}/end", id).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void getTimeRecord_whenRecordExists_EXPECT_statusOk() throws Exception {
        Long id = 1L;
        TimeRecord record = new TimeRecord();
        record.setId(id);
        record.setEmployeeId(100L);
        record.setTaskId(1L);

        when(timeRecordService.findById(id)).thenReturn(Optional.of(record));

        mockMvc.perform(get("/api/time-records/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.employeeId").value(100));
    }

    @Test
    void getTimeRecord_whenRecordNotExists_EXPECT_statusNotFound() throws Exception {
        Long id = 999L;
        when(timeRecordService.findById(id)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/time-records/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void getEmployeeTimeRecords_EXPECT_statusOk() throws Exception {
        Long employeeId = 100L;
        String from = "2026-01-01T00:00:00";
        String to = "2026-12-31T23:59:59";

        mockMvc.perform(get("/api/time-records/employee/{employeeId}", employeeId)
                        .param("from", from)
                        .param("to", to))
                .andExpect(status().isOk());

        verify(timeRecordService).findByEmployeeAndPeriod(eq(employeeId), any(), any());
    }

    @Test
    void getTaskTimeRecords_EXPECT_statusOk() throws Exception {
        Long taskId = 1L;

        mockMvc.perform(get("/api/time-records/task/{taskId}", taskId))
                .andExpect(status().isOk());

        verify(timeRecordService).findByTaskId(taskId);
    }
}