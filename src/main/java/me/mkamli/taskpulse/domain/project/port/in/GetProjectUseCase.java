package me.mkamli.taskpulse.domain.project.port.in;

import me.mkamli.taskpulse.domain.project.model.Project;

import java.util.List;
import java.util.Optional;

public interface GetProjectUseCase {
    Project getById(Long id);
    Project getByKey(String key);
    Project getByName(String name);
    List<Project> getAllProjects();
}
