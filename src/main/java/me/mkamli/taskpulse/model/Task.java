package me.mkamli.taskpulse.model;

import me.mkamli.taskpulse.dto.ProjectStatus;
import me.mkamli.taskpulse.dto.TaskPriority;
import me.mkamli.taskpulse.dto.TaskStatus;

import java.time.LocalDateTime;

public class Task {
    private int id;
    private String codetask;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private LocalDateTime completedAt;
}
