package me.mkamli.taskpulse.domain.project.port.in;

public interface DeleteProjectUseCase {
    boolean deleteById(Long id);
    boolean deleteByKey(String key);
}
