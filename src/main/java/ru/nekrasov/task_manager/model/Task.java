package ru.nekrasov.task_manager.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@Schema(description = "Сущность задачи")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Уникальный идентификатор", example = "1")
    private Long id;

    @NotBlank(message = "Заголовок задачи не может быть пустым")
    @Column(nullable = false)
    @Schema(description = "Заголовок задачи", example = "Купить молоко")
    private String title;

    @Schema(description = "Детальное описание задачи", example = "Пойти в магази...")
    private String description;

    @NotNull(message = "Дата выполнения обязательна")
    @Column(name = "due_date", nullable = false)
    @Schema(description = "Дата и время дедлайна", example = "2026-05-15T10:00:00")
    private LocalDateTime dueDate;

    @Column(nullable = false)
    @Schema(description = "Статус выполнения", example = "false")
    private boolean completed = false;

    @Column(name = "created_at", updatable = false)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Дата создания (проставляется автоматически)", example = "2026-05-09T20:30:00")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}