package ru.nekrasov.task_manager.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.nekrasov.task_manager.model.Task;
import ru.nekrasov.task_manager.model.TaskPeriod;
import ru.nekrasov.task_manager.repository.TaskRepository;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(Task task) {
        if (task.getCreatedAt() == null) {
            task.setCreatedAt(LocalDateTime.now());
        }
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks(TaskPeriod period, Boolean completed) {
        if (period == null) {
            if (completed != null) {
                return taskRepository.findByCompleted(completed);
            }
            return taskRepository.findAll();
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = now;
        LocalDateTime end;

        switch (period) {
            case today:
                end = now.with(LocalTime.MAX);
                break;
            case week:
                end = now.plusWeeks(1);
                break;
            case month:
                end = now.plusMonths(1);
                break;
            default:
                end = now.plusYears(100); // На случай, если появятся новые периоды в будущем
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
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Невозможно удалить: задача с id " + id + " не найдена");
        }
        taskRepository.deleteById(id);
    }
}