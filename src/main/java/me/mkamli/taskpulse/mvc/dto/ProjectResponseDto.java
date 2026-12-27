package me.mkamli.taskpulse.dto;

import me.mkamli.taskpulse.mvc.model.ProjectStatus;

public record ProjectResponseDto(
        Long id,
        String name,
        String key,
        String description,
        ProjectStatus status,
        int taskCounter
) { }
