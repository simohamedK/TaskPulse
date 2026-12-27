package me.mkamli.taskpulse.infrastructure.out.persistence.project;

import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.port.out.ProjectRepositoryPort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class ProjectJpaAdapter implements ProjectRepositoryPort {

    private final SpringDataProjectRepository springDataRepository;
    private final ProjectPersistenceMapper mapper;

    public ProjectJpaAdapter(SpringDataProjectRepository springDataRepository, ProjectPersistenceMapper mapper) {
        this.springDataRepository = springDataRepository;
        this.mapper = mapper;
    }


    @Override
    public Project save(Project project) {
        ProjectJpaEntity entityToSave = mapper.toProjectJpaEntity(project);
        ProjectJpaEntity savedEntity =springDataRepository.save(entityToSave);
        return mapper.toProject(savedEntity);
    }

    @Override
    public Optional<Project> findById(Long id) {
        return  springDataRepository.findById(id)
                    .map(mapper::toProject);
    }

    @Override
    public Optional<Project> findByKey(String key) {
        return springDataRepository.findByKey(key)
                    .map(mapper::toProject);
    }

    @Override
    public Optional<Project> findByName(String name) {
        return springDataRepository.findByName(name)
                .map(mapper::toProject);
    }

   /* @Override
    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }*/

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return springDataRepository.existsByNameIgnoreCase(name);
    }

    @Override
    public boolean existsByNameIgnoreCaseAndIdNot(String name, Long excludedId) {
        return springDataRepository.existsByNameIgnoreCaseAndIdNot(name, excludedId);
    }

    @Override
    public boolean existsByKeyIgnoreCaseAndIdNot(String key, Long excludedId) {
        return springDataRepository.existsByKeyIgnoreCaseAndIdNot(key, excludedId);
    }

    @Override
    public boolean existsByKey(String key) {
        return springDataRepository.existsByKey(key);
    }

    @Override
    public List<Project> findAll() {
        return springDataRepository.findAll()
                .stream()
                .map(mapper::toProject)
                .toList();
    }

    @Override
    @Transactional
    public boolean deleteById(Long id) {
        if (!springDataRepository.existsById(id)) {
            return false;
        }
        springDataRepository.deleteById(id);
        return true;
    }

    @Override
    @Transactional
    public boolean deleteByKey(String key) {
        if (key == null || key.isBlank()) {
            return false;
        }
        return springDataRepository.deleteByKeyIgnoreCase(key.trim().toUpperCase()) > 0;
    }
}
