package com.task_service.Task_service.DTO;

import com.task_service.Task_service.Model.Task;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private Task.TaskStatus status;
    private Task.TaskPriority priority;
    private Long assigneeId;
    private Long reporterId;
    private Long projectId;
    private String category;
    private String tags;
    private LocalDateTime dueDate;
}
