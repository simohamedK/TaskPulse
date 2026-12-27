package me.mkamli.taskpulse.infrastructure.out.persistence.project;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;



public interface SpringDataProjectRepository extends JpaRepository<ProjectJpaEntity, Long> {

    Optional<ProjectJpaEntity> findByKey(String key);

    Optional<ProjectJpaEntity> findByName(String name);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    boolean existsByKeyIgnoreCaseAndIdNot(String key, Long id);

    boolean existsByKey(String key);

    long deleteByKeyIgnoreCase(String key);
}
