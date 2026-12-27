package me.mkamli.taskpulse.repository;

import me.mkamli.taskpulse.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Boolean existsByNameIgnoreCase(String name);
    Boolean existsByKey(String projectKey);

    Optional<Project> findByKey(String key);
}
