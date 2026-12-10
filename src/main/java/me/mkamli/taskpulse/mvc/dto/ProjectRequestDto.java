package me.mkamli.taskpulse.dto;

import jakarta.validation.constraints.*;

public record ProjectRequestDto(
        @NotBlank(message = "Project name is required")
        @Size(max = 80,min = 3,message = "Project name must not exceed 80 characters")
        String name,

        @NotBlank(message = "Project key is required")
        @Size(max = 10,min = 2, message = "Project key must not exceed 10 characters")
        String key,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description

) {}
