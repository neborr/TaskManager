package ru.nekrasov.task_manager.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.nekrasov.task_manager.model.Task;
import ru.nekrasov.task_manager.repository.TaskRepository;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks(String period, Boolean completed) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = now;
        LocalDateTime end;

        switch (period != null ? period.toLowerCase() : "all") {
            case "today":
                // До конца текущего дня (23:59:59)
                end = now.with(LocalTime.MAX);
                break;
            case "week":
                end = now.plusWeeks(1);
                break;
            case "month":
                end = now.plusMonths(1);
                break;
            default:
                if (completed != null) {
                    return taskRepository.findByCompleted(completed);
                }
                return taskRepository.findAll();
        }

        if (completed != null) {
            return taskRepository.findByDueDateBetweenAndCompleted(start, end, completed);
        }
        return taskRepository.findByDueDateBetween(start, end);
    }

    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена с id: " + id));

        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setDueDate(taskDetails.getDueDate());
        task.setCompleted(taskDetails.isCompleted());

        return taskRepository.save(task);
    }

    public Task toggleStatus(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена с id: " + id));
        task.setCompleted(!task.isCompleted());
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}