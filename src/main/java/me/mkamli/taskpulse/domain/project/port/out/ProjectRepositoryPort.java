package me.mkamli.taskpulse.domain.project.port.out;

import me.mkamli.taskpulse.domain.project.model.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectRepositoryPort {
    Project save(Project project);
    Optional <Project> findById(Long id);
    Optional <Project> findByKey(String key);
    Optional <Project> findByName(String name);
    boolean existsByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCaseAndIdNot(String name, Long excludedId);
    boolean existsByKeyIgnoreCaseAndIdNot(String key, Long excludedId);
    boolean existsByKey(String key);
    List<Project> findAll();
    boolean deleteById(Long id);
    boolean deleteByKey(String key);
}
