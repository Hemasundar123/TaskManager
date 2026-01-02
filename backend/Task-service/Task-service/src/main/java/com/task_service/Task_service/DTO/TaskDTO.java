package com.task_service.Task_service.DTO;

import com.task_service.Task_service.Model.Task;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDTO{
    private Long id;
    private String title;
    private String description;
    private Task.TaskStatus status;
    private Task.TaskPriority priority;
    private Long assigneeId;
    private String assigneeName;
    private Long reporterId;
    private String reporterName;
    private String category;
    private String tags;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
