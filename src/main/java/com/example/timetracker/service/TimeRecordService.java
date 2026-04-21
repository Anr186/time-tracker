package com.example.timetracker.service;

import com.example.timetracker.exception.ResourceNotFoundException;
import com.example.timetracker.mapper.TimeRecordMapper;
import com.example.timetracker.model.TimeRecord;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TimeRecordService {

    private final TimeRecordMapper timeRecordMapper;

    public TimeRecordService(TimeRecordMapper timeRecordMapper) {
        this.timeRecordMapper = timeRecordMapper;
    }

    public TimeRecord startWork(TimeRecord record) {
        if (record.getStartTime() == null) {
            record.setStartTime(LocalDateTime.now());
        }
        timeRecordMapper.insert(record);
        return timeRecordMapper.findById(record.getId()).orElseThrow(() -> new ResourceNotFoundException("TimeRecord not found with id: " + record.getId()));
    }

    public void endWork(Long id, LocalDateTime endTime, String description) {
        if (endTime == null) {
            endTime = LocalDateTime.now();
        }
        timeRecordMapper.updateEndTime(id, endTime, description);
    }

    public Optional<TimeRecord> findById(Long id) {
        return timeRecordMapper.findById(id);
    }

    public List<TimeRecord> findByEmployeeAndPeriod(Long employeeId, LocalDateTime from, LocalDateTime to) {
        return timeRecordMapper.findByEmployeeAndPeriod(employeeId, from, to);
    }

    public List<TimeRecord> findByTaskId(Long taskId) {
        return timeRecordMapper.findByTaskId(taskId);
    }
}