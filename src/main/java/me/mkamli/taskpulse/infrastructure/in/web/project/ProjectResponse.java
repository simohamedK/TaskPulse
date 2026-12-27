package me.mkamli.taskpulse.infrastructure.in.web.project;

import me.mkamli.taskpulse.domain.project.model.ProjectStatus;

public record ProjectResponse(
        Long id,
        String name,
        String key,
        String description,
        ProjectStatus status,
        int taskCounter
) {
}
