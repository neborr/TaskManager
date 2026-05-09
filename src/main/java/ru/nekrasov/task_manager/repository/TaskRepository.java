package ru.nekrasov.task_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.nekrasov.task_manager.model.Task;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByDueDateBetween(LocalDateTime start, LocalDateTime end);

    List<Task> findByDueDateBetweenAndCompleted(LocalDateTime start, LocalDateTime end, boolean completed);

    List<Task> findByCompleted(boolean completed);
}