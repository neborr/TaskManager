package ru.nekrasov.task_manager.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.nekrasov.task_manager.model.Task;
import ru.nekrasov.task_manager.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    // Создание задачи
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@Valid @RequestBody Task task) {
        return taskService.createTask(task);
    }

    // Получение списка с фильтрацией
    @GetMapping
    public List<Task> getTasks(
            @RequestParam(required = false) String period,
            @RequestParam(required = false) Boolean completed) {
        return taskService.getAllTasks(period, completed);
    }

    // Редактирование задачи
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // Установление/снятие метки выполнения
    @PatchMapping("/{id}/status")
    public Task toggleTaskStatus(@PathVariable Long id) {
        return taskService.toggleStatus(id);
    }

    // Удаление задачи
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}