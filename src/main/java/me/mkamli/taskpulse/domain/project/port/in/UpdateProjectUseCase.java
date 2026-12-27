package me.mkamli.taskpulse.domain.project.port.in;

import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.model.ProjectStatus;

public interface UpdateProjectUseCase {

    Project updateProject(UpdateProjectCommand command);

    record UpdateProjectCommand(Long id,String name,String key, String description, ProjectStatus status){}
}
