package me.mkamli.taskpulse.infrastructure.in.web.project;

import jakarta.validation.constraints.NotNull;
import me.mkamli.taskpulse.domain.project.model.ProjectStatus;

record UpdateProjectStatusRequest(
        @NotNull(message = "Project status is required")
        ProjectStatus status
) {
}
