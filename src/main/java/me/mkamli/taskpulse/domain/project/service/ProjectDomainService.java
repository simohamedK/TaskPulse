package me.mkamli.taskpulse.domain.project.service;

import me.mkamli.taskpulse.domain.exception.DuplicateResourceException;
import me.mkamli.taskpulse.domain.exception.InvalidFieldException;
import me.mkamli.taskpulse.domain.exception.ResourceNotFoundException;
import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.model.ProjectStatus;
import me.mkamli.taskpulse.domain.project.port.in.*;
import me.mkamli.taskpulse.domain.project.port.out.ProjectRepositoryPort;

import java.security.InvalidParameterException;
import java.util.List;

public class ProjectDomainService implements
        CreateProjectUseCase,
        GetProjectUseCase,
        UpdateProjectUseCase,
        UpdateProjectStatusUseCase{

    private final ProjectRepositoryPort projectRepositoryPort;

    public ProjectDomainService(ProjectRepositoryPort projectRepositoryPort) {
        this.projectRepositoryPort = projectRepositoryPort;
    }


    @Override
    public Project createProject(CreateProjectCommand command) {
        String nameNormalized = command.name().trim();
        String keyNormalized = command.key().trim().toUpperCase();
        String descriptionNormalized = command.description() != null ? command.description().trim() : null;

        if(nameNormalized.isEmpty() || keyNormalized.isEmpty()){
            throw new InvalidFieldException("Name or Key cannot be empty");
        }
        if(projectRepositoryPort.existsByKey(keyNormalized) || projectRepositoryPort.existsByNameIgnoreCase(nameNormalized)){
            throw new InvalidParameterException("Project already exists");
        }

        Project project = new Project();

        project.setName(nameNormalized);
        project.setKey(keyNormalized);
        project.setDescription(descriptionNormalized);

        return projectRepositoryPort.save(project);
    }

    @Override
    public Project getById(Long id) {
        return projectRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No such project by id : " + id));
    }

    @Override
    public Project getByKey(String key) {
        String keyNormalized = key.trim().toUpperCase();
        return projectRepositoryPort.findByKey(keyNormalized)
                .orElseThrow(() -> new ResourceNotFoundException("No such project by key : " + key));
    }

    @Override
    public Project getByName(String name) {
        String nameNormalized = name.trim();
        return projectRepositoryPort.findByName(nameNormalized)
                .orElseThrow(() -> new ResourceNotFoundException("No such project by name : " + name));
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepositoryPort.findAll();
    }

    @Override
    public Project updateProjectStatus(Long id, ProjectStatus status) {
        Project project = getById(id);
        if(project.getStatus() == status){
            throw new DuplicateResourceException("Project status already exists");
        }
        project.setStatus(status);
        return projectRepositoryPort.save(project);
    }

    @Override
    public Project updateProject(UpdateProjectCommand command) {
        Project project = getById(command.id());

        String nameNormalized = command.name() != null ? command.name().trim() : "";
        String descriptionNormalized = command.description() != null ? command.description().trim() : null;

        if (nameNormalized.isEmpty()) {
            throw new InvalidFieldException("Name cannot be empty");
        }
        if (projectRepositoryPort.existsByNameIgnoreCaseAndIdNot(nameNormalized, command.id())) {
            throw new DuplicateResourceException("Project already exists by name : " + nameNormalized);
        }
        if (command.status() != null && project.getStatus() == command.status()) {
            throw new DuplicateResourceException("Project status already exists");
        }

        project.setName(nameNormalized);
        project.setDescription(descriptionNormalized);
        if (command.status() != null) {
            project.setStatus(command.status());
        }

        return projectRepositoryPort.save(project);
    }
}
