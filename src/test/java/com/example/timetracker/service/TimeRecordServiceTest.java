package com.example.timetracker.service;

import com.example.timetracker.mapper.TimeRecordMapper;
import com.example.timetracker.model.TimeRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TimeRecordServiceTest {

    @Mock
    private TimeRecordMapper timeRecordMapper;

    @InjectMocks
    private TimeRecordService timeRecordService;

    @Test
    void startWork_whenStartTimeIsNull_EXPECT_startTimeSetToNow() {
        TimeRecord inputRecord = new TimeRecord();
        inputRecord.setEmployeeId(100L);
        inputRecord.setTaskId(1L);
        inputRecord.setStartTime(null);
        inputRecord.setDescription("Working");

        TimeRecord savedRecord = new TimeRecord();
        savedRecord.setId(1L);
        savedRecord.setEmployeeId(100L);
        savedRecord.setTaskId(1L);
        savedRecord.setStartTime(LocalDateTime.now());
        savedRecord.setDescription("Working");

        doAnswer(invocation -> {
            TimeRecord r = invocation.getArgument(0);
            r.setId(1L);
            return null;
        }).when(timeRecordMapper).insert(any(TimeRecord.class));

        when(timeRecordMapper.findById(1L)).thenReturn(Optional.of(savedRecord));

        TimeRecord result = timeRecordService.startWork(inputRecord);

        assertNotNull(result.getStartTime());
        verify(timeRecordMapper, times(1)).insert(any(TimeRecord.class));
    }

    @Test
    void startWork_whenStartTimeProvided_EXPECT_useProvidedTime() {
        LocalDateTime providedTime = LocalDateTime.of(2026, 1, 15, 10, 30);
        TimeRecord inputRecord = new TimeRecord();
        inputRecord.setEmployeeId(100L);
        inputRecord.setTaskId(1L);
        inputRecord.setStartTime(providedTime);

        TimeRecord savedRecord = new TimeRecord();
        savedRecord.setId(1L);
        savedRecord.setStartTime(providedTime);

        doAnswer(invocation -> {
            TimeRecord r = invocation.getArgument(0);
            r.setId(1L);
            return null;
        }).when(timeRecordMapper).insert(any(TimeRecord.class));

        when(timeRecordMapper.findById(1L)).thenReturn(Optional.of(savedRecord));

        TimeRecord result = timeRecordService.startWork(inputRecord);

        assertEquals(providedTime, result.getStartTime());
    }

    @Test
    void startWork_EXPECT_insertCalledOnce() {
        TimeRecord inputRecord = new TimeRecord();
        inputRecord.setEmployeeId(100L);
        inputRecord.setTaskId(1L);

        TimeRecord savedRecord = new TimeRecord();
        savedRecord.setId(1L);

        doAnswer(invocation -> {
            TimeRecord r = invocation.getArgument(0);
            r.setId(1L);
            return null;
        }).when(timeRecordMapper).insert(any(TimeRecord.class));

        when(timeRecordMapper.findById(1L)).thenReturn(Optional.of(savedRecord));

        timeRecordService.startWork(inputRecord);

        verify(timeRecordMapper, times(1)).insert(inputRecord);
    }

    @Test
    void endWork_whenEndTimeIsNull_EXPECT_endTimeSetToNow() {
        Long id = 1L;
        LocalDateTime endTime = null;
        String description = "Done";

        timeRecordService.endWork(id, endTime, description);

        verify(timeRecordMapper, times(1)).updateEndTime(eq(id), any(LocalDateTime.class), eq(description));
    }

    @Test
    void endWork_whenEndTimeProvided_EXPECT_useProvidedTime() {
        Long id = 1L;
        LocalDateTime providedEndTime = LocalDateTime.of(2026, 1, 15, 12, 0);
        String description = "Done";

        timeRecordService.endWork(id, providedEndTime, description);

        verify(timeRecordMapper, times(1)).updateEndTime(id, providedEndTime, description);
    }

    @Test
    void endWork_EXPECT_mapperCalledWithCorrectDescription() {
        Long id = 1L;
        LocalDateTime endTime = LocalDateTime.now();
        String description = "Updated description";

        timeRecordService.endWork(id, endTime, description);

        verify(timeRecordMapper, times(1)).updateEndTime(id, endTime, description);
    }

    @Test
    void findById_whenRecordExists_EXPECT_returnRecord() {
        Long id = 1L;
        TimeRecord expectedRecord = new TimeRecord();
        expectedRecord.setId(id);
        expectedRecord.setEmployeeId(100L);

        when(timeRecordMapper.findById(id)).thenReturn(Optional.of(expectedRecord));

        Optional<TimeRecord> result = timeRecordService.findById(id);

        assertTrue(result.isPresent());
        assertEquals(id, result.get().getId());
        assertEquals(100L, result.get().getEmployeeId());
    }

    @Test
    void findById_whenRecordNotExists_EXPECT_returnEmpty() {
        Long id = 999L;
        when(timeRecordMapper.findById(id)).thenReturn(Optional.empty());

        Optional<TimeRecord> result = timeRecordService.findById(id);

        assertTrue(result.isEmpty());
    }

    @Test
    void findByEmployeeAndPeriod_EXPECT_mapperCalledWithCorrectParams() {
        Long employeeId = 100L;
        LocalDateTime from = LocalDateTime.of(2026, 1, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2026, 12, 31, 23, 59);

        timeRecordService.findByEmployeeAndPeriod(employeeId, from, to);

        verify(timeRecordMapper, times(1)).findByEmployeeAndPeriod(employeeId, from, to);
    }

    @Test
    void findByTaskId_EXPECT_mapperCalledWithCorrectTaskId() {
        Long taskId = 5L;

        timeRecordService.findByTaskId(taskId);

        verify(timeRecordMapper, times(1)).findByTaskId(taskId);
    }
}