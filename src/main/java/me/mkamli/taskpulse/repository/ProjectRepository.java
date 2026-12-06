package me.mkamli.taskpulse.repository;

import me.mkamli.taskpulse.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
