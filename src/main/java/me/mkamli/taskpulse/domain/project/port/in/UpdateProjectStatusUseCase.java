package me.mkamli.taskpulse.domain.project.port.in;

import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.model.ProjectStatus;

public interface UpdateProjectStatusUseCase {
    Project updateProjectStatus(Long id, ProjectStatus status);
}
