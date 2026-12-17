package me.mkamli.taskpulse.infrastructure.in.web.project;

import jakarta.validation.Valid;
import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.model.ProjectStatus;
import me.mkamli.taskpulse.domain.project.port.in.CreateProjectUseCase;
import me.mkamli.taskpulse.domain.project.port.in.GetProjectUseCase;
import me.mkamli.taskpulse.domain.project.port.in.UpdateProjectStatusUseCase;
import me.mkamli.taskpulse.domain.project.port.in.UpdateProjectUseCase;
import org.springframework.boot.autoconfigure.context.ResourceBasedMessageSourceConfigurer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
    private final CreateProjectUseCase createProjectUseCase;
    private final GetProjectUseCase getProjectUseCase;
    private final UpdateProjectUseCase updateProjectUseCase;
    public final UpdateProjectStatusUseCase updateProjectStatusUseCase;
    private final ProjectWebMapper  projectWebMapper;


    public ProjectController(CreateProjectUseCase createProjectUseCase, GetProjectUseCase getProjectUseCase, UpdateProjectUseCase updateProjectUseCase, UpdateProjectStatusUseCase updateProjectStatusUseCase, ProjectWebMapper projectWebMapper) {
        this.createProjectUseCase = createProjectUseCase;
        this.getProjectUseCase = getProjectUseCase;
        this.updateProjectUseCase = updateProjectUseCase;
        this.updateProjectStatusUseCase = updateProjectStatusUseCase;
        this.projectWebMapper = projectWebMapper;
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody CreateProjectRequest projectRequest) {
        Project created = createProjectUseCase.createProject(projectWebMapper.toCreateCommand(projectRequest));
        return ResponseEntity.status(HttpStatus.CREATED).body(projectWebMapper.toResponse(created));
    }
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAll() {
        List<ProjectResponse> response = getProjectUseCase.getAllProjects()
                .stream()
                .map(projectWebMapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(projectWebMapper.toResponse(getProjectUseCase.getById(id)));
    }

    @GetMapping("/key/{key}")
    public ResponseEntity<ProjectResponse> getByKey(@PathVariable String key) {
        return ResponseEntity.ok(projectWebMapper.toResponse(getProjectUseCase.getByKey(key)));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ProjectResponse> getByName(@PathVariable String name) {
        return ResponseEntity.ok(projectWebMapper.toResponse(getProjectUseCase.getByName(name)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateProjectRequest updateProjectRequest) {
        Project updated = updateProjectUseCase.updateProject(projectWebMapper.toUpdateCommand(id, updateProjectRequest));
        return ResponseEntity.ok(projectWebMapper.toResponse(updated));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ProjectResponse> updateStatus(@PathVariable Long id, @Valid @RequestBody ProjectStatus projectStatus) {
        Project updated = updateProjectStatusUseCase.updateProjectStatus(id,projectStatus);
        return ResponseEntity.ok(projectWebMapper.toResponse(updated));
    }
}
