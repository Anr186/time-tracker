package com.example.timetracker.mapper;

import com.example.timetracker.model.Task;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface TaskMapper {

    @Insert("INSERT INTO tasks(title, description, status) " + "VALUES(#{title}, #{description}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Task task);

    @Select("SELECT id, title, description, status, created_at as createdAt " + "FROM tasks WHERE id = #{id}")
    Optional<Task> findById(Long id);

    @Select("SELECT id, title, description, status, created_at as createdAt " + "FROM tasks ORDER BY id")
    List<Task> findAll();

    @Update("UPDATE tasks SET status = #{status} WHERE id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") Task.TaskStatus status);

    @Delete("DELETE FROM tasks WHERE id = #{id}")
    void deleteById(Long id);
}