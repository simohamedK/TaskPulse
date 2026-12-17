package me.mkamli.taskpulse.infrastructure.in.web.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateProjectRequest(
        @NotBlank(message = "Project name is required")
        @Size(max = 120, message = "Project name must not exceed 120 characters")
        String name,

        @NotBlank(message = "Project key is required")
        @Size(max = 20, message = "Project key must not exceed 20 characters")
        String key,

        @Size(max = 1000, message = "Project description must not exceed 1000 characters")
        String description
) {}
