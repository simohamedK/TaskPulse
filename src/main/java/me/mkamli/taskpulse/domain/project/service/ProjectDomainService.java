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
import java.util.Objects;

public class ProjectDomainService implements
        CreateProjectUseCase,
        GetProjectUseCase,
        UpdateProjectUseCase,
        UpdateProjectStatusUseCase,
        DeleteProjectUseCase
{

    private final ProjectRepositoryPort projectRepositoryPort;

    public ProjectDomainService(ProjectRepositoryPort projectRepositoryPort) {
        this.projectRepositoryPort = projectRepositoryPort;
    }


    @Override
    public Project createProject(CreateProjectCommand command) {
        String nameNormalized = command.name().trim();
        String keyNormalized = command.key().trim().toUpperCase();
        String descriptionNormalized = command.description() != null ? command.description().trim() : null;


        if(projectRepositoryPort.existsByKey(keyNormalized) || projectRepositoryPort.existsByNameIgnoreCase(nameNormalized)){
            throw new DuplicateResourceException("Project already exists");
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
        String keyNormalized = command.key() != null ? command.key().trim().toUpperCase() : "";

        if (nameNormalized.isEmpty()) {
            throw new InvalidFieldException("Name cannot be empty");
        }
        if (keyNormalized.isEmpty()) {
            throw new InvalidFieldException("Key cannot be empty");
        }

        boolean isKeyChanging = !Objects.equals(keyNormalized, project.getKey());
        if (isKeyChanging && project.getTaskCounter() > 0) {
            throw new InvalidFieldException("Key cannot be changed while project has tasks");
        }

        if (projectRepositoryPort.existsByNameIgnoreCaseAndIdNot(nameNormalized, command.id())) {
            throw new DuplicateResourceException("Project already exists by name : " + nameNormalized);
        }

        if (isKeyChanging && projectRepositoryPort.existsByKeyIgnoreCaseAndIdNot(keyNormalized, command.id())) {
            throw new DuplicateResourceException("Project already exists by key : " + keyNormalized);
        }

        project.setName(nameNormalized);
        project.setDescription(descriptionNormalized);
        project.setKey(keyNormalized);

        if (command.status() != null) {
            project.setStatus(command.status());
        }

        return projectRepositoryPort.save(project);
    }

    @Override
    public boolean deleteById(Long id) {
        Project project = getById(id);
        if(project==null){
            throw new ResourceNotFoundException("No such project by ID : " + id);
        }
        if(project.getTaskCounter()>0){
            throw new InvalidFieldException("Project has tasks");
        }

        return projectRepositoryPort.deleteById(id);
    }

    @Override
    public boolean deleteByKey(String key) {
        Project project = getByKey(key);
        if(project==null){
            throw new ResourceNotFoundException("No such project by key : " + key);
        }

        if(project.getTaskCounter()>0){
            throw new InvalidFieldException("Project has tasks");
        }

        return projectRepositoryPort.deleteByKey(key);
        //ou return projectRepositoryPort.deleteById(project.getId());
    }
}
