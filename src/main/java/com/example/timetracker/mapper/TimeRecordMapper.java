package com.example.timetracker.mapper;

import com.example.timetracker.model.TimeRecord;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Mapper
public interface TimeRecordMapper {

    @Insert("INSERT INTO time_records(employee_id, task_id, start_time, end_time, description) " + "VALUES(#{employeeId}, #{taskId}, #{startTime}, #{endTime}, #{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(TimeRecord timeRecord);

    @Select("SELECT id, employee_id as employeeId, task_id as taskId, " + "start_time as startTime, end_time as endTime, description " + "FROM time_records WHERE id = #{id}")
    Optional<TimeRecord> findById(Long id);


    @Select("SELECT id, employee_id as employeeId, task_id as taskId, " +
            "start_time as startTime, end_time as endTime, description " +
            "FROM time_records " +
            "WHERE employee_id = #{employeeId} " +
            "AND start_time >= #{from} " +
            "AND start_time <= #{to} " +
            "ORDER BY start_time")
    List<TimeRecord> findByEmployeeAndPeriod(@Param("employeeId") Long employeeId, @Param("from") LocalDateTime from, @Param("to") LocalDateTime to);


    @Update("UPDATE time_records " + "SET end_time = #{endTime}, description = #{description} " + "WHERE id = #{id}")
    void updateEndTime(@Param("id") Long id, @Param("endTime") LocalDateTime endTime, @Param("description") String description);

    @Select("SELECT id, employee_id as employeeId, task_id as taskId, " +
            "start_time as startTime, end_time as endTime, description " +
            "FROM time_records WHERE task_id = #{taskId} ORDER BY start_time")
    List<TimeRecord> findByTaskId(Long taskId);
}