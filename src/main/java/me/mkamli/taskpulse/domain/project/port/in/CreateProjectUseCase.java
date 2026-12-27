package me.mkamli.taskpulse.domain.project.port.in;

import me.mkamli.taskpulse.domain.project.model.Project;

public interface CreateProjectUseCase {

    Project createProject(CreateProjectCommand command);

    record CreateProjectCommand(String name,String key,String description) {}
}
