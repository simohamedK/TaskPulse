package me.mkamli.taskpulse.infrastructure.out.persistence.project;

import me.mkamli.taskpulse.domain.project.model.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectPersistenceMapper {

    public Project toProject(ProjectJpaEntity projectEntity) {
        if (projectEntity == null) {
            return null;
        }
        Project project = new Project();
        project.setId(projectEntity.getId());
        project.setName(projectEntity.getName());
        project.setDescription(projectEntity.getDescription());
        project.setKey(projectEntity.getKey());
        project.setStatus(projectEntity.getStatus());
        project.setTaskCounter(projectEntity.getTaskCounter());
        return project;
    }

    public ProjectJpaEntity toProjectJpaEntity(Project project) {
        if (project == null) {
            return null;
        }
        ProjectJpaEntity projectJpaEntity = new ProjectJpaEntity();
        projectJpaEntity.setId(project.getId());
        projectJpaEntity.setKey(project.getKey());
        projectJpaEntity.setName(project.getName());
        projectJpaEntity.setDescription(project.getDescription());
        projectJpaEntity.setStatus(project.getStatus());
        projectJpaEntity.setTaskCounter(project.getTaskCounter());
        return projectJpaEntity;
    }
}
