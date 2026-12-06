package me.mkamli.taskpulse.repository;

import me.mkamli.taskpulse.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
