package me.mkamli.taskpulse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import me.mkamli.taskpulse.mvc.model.ProjectStatus;

public record UpdateProjectDto(
        Long id,
        @NotBlank(message = "Project name is required")
        @Size(max = 80,min = 3,message = "Project name must not exceed 80 characters")
        String name,
        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description,
        @Size(max = 20, message ="Status must not exceed 20 characters" )
        @NotNull @NotBlank @NotEmpty
        ProjectStatus status
) {}
