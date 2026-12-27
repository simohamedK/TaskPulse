package me.mkamli.taskpulse.domain.project.service;

import me.mkamli.taskpulse.domain.exception.DuplicateResourceException;
import me.mkamli.taskpulse.domain.exception.InvalidFieldException;
import me.mkamli.taskpulse.domain.exception.ResourceNotFoundException;
import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.model.ProjectStatus;
import me.mkamli.taskpulse.domain.project.port.in.CreateProjectUseCase.CreateProjectCommand;
import me.mkamli.taskpulse.domain.project.port.in.UpdateProjectUseCase.UpdateProjectCommand;
import me.mkamli.taskpulse.domain.project.port.out.ProjectRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectDomainServiceTest {

    @Mock
    private ProjectRepositoryPort projectRepositoryPort;

    @InjectMocks
    private ProjectDomainService projectDomainService;

    private Project buildProject(
            Long id,
            String name,
            String key,
            String description,
            ProjectStatus status,
            int taskCounter
    ) {
        Project project = new Project();
        project.setId(id);
        project.setName(name);
        project.setKey(key);
        project.setDescription(description);
        project.setStatus(status);
        project.setTaskCounter(taskCounter);
        return project;
    }

    // ==================== createProject ====================

    @Test
    void should_create_project_when_key_and_name_are_unique() {
        // Arrange
        CreateProjectCommand command = new CreateProjectCommand(
                "TaskPulse Core",
                "TP",
                "Gestion de tâches"
        );
        when(projectRepositoryPort.existsByKey("TP")).thenReturn(false);
        when(projectRepositoryPort.existsByNameIgnoreCase("TaskPulse Core")).thenReturn(false);

        Project saved = buildProject(1L, "TaskPulse Core", "TP", "Gestion de tâches", ProjectStatus.ACTIVE, 0);
        when(projectRepositoryPort.save(any(Project.class))).thenReturn(saved);

        // Act
        Project result = projectDomainService.createProject(command);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("TaskPulse Core", result.getName());
        assertEquals("TP", result.getKey());
        verify(projectRepositoryPort).save(any(Project.class));
    }

    @Test
    void should_throw_duplicate_exception_when_key_already_exists_on_create() {
        // Arrange
        CreateProjectCommand command = new CreateProjectCommand("TaskPulse Core", "TP", "Desc");
        when(projectRepositoryPort.existsByKey(anyString())).thenReturn(true);

        // Act & Assert
        assertThrows(
                DuplicateResourceException.class,
                () -> projectDomainService.createProject(command)
        );
        verify(projectRepositoryPort, never()).save(any(Project.class));
    }

    @Test
    void should_throw_duplicate_exception_when_name_already_exists_on_create() {
        // Arrange
        CreateProjectCommand command = new CreateProjectCommand("TaskPulse Core", "TP", "Desc");
        when(projectRepositoryPort.existsByKey(anyString())).thenReturn(false);
        when(projectRepositoryPort.existsByNameIgnoreCase(anyString())).thenReturn(true);

        // Act & Assert
        assertThrows(
                DuplicateResourceException.class,
                () -> projectDomainService.createProject(command)
        );
        verify(projectRepositoryPort, never()).save(any(Project.class));
    }

    // ==================== getById ====================

    @Test
    void should_return_project_when_found_by_id() {
        // Arrange
        Project expected = buildProject(1L, "TaskPulse", "TP", "Desc", ProjectStatus.ACTIVE, 2);
        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(expected));

        // Act
        Project result = projectDomainService.getById(1L);

        // Assert
        assertEquals(1L, result.getId());
        assertEquals("TP", result.getKey());
        verify(projectRepositoryPort).findById(1L);
    }

    @Test
    void should_throw_not_found_exception_when_id_does_not_exist() {
        // Arrange
        when(projectRepositoryPort.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                ResourceNotFoundException.class,
                () -> projectDomainService.getById(99L)
        );
    }

    // ==================== getByKey ====================

    @Test
    void should_return_project_when_found_by_key() {
        // Arrange
        Project expected = buildProject(1L, "TaskPulse", "TP", "Desc", ProjectStatus.ACTIVE, 0);
        when(projectRepositoryPort.findByKey("TP")).thenReturn(Optional.of(expected));

        // Act
        Project result = projectDomainService.getByKey("TP");

        // Assert
        assertEquals("TP", result.getKey());
        verify(projectRepositoryPort).findByKey("TP");
    }

    @Test
    void should_throw_not_found_exception_when_key_does_not_exist() {
        // Arrange
        when(projectRepositoryPort.findByKey("UNKNOWN")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                ResourceNotFoundException.class,
                () -> projectDomainService.getByKey("UNKNOWN")
        );
    }

    // ==================== getByName ====================

    @Test
    void should_return_project_when_found_by_name() {
        // Arrange
        Project expected = buildProject(1L, "TaskPulse", "TP", "Desc", ProjectStatus.ACTIVE, 0);
        when(projectRepositoryPort.findByName("TaskPulse")).thenReturn(Optional.of(expected));

        // Act
        Project result = projectDomainService.getByName("TaskPulse");

        // Assert
        assertEquals("TaskPulse", result.getName());
        verify(projectRepositoryPort).findByName("TaskPulse");
    }

    @Test
    void should_throw_not_found_exception_when_name_does_not_exist() {
        // Arrange
        when(projectRepositoryPort.findByName("Missing")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                ResourceNotFoundException.class,
                () -> projectDomainService.getByName("Missing")
        );
    }

    // ==================== getAllProjects ====================

    @Test
    void should_return_all_projects() {
        // Arrange
        List<Project> projects = List.of(
                buildProject(1L, "Alpha", "ALP", "D1", ProjectStatus.ACTIVE, 1),
                buildProject(2L, "Beta", "BET", "D2", ProjectStatus.ACTIVE, 3)
        );
        when(projectRepositoryPort.findAll()).thenReturn(projects);

        // Act
        List<Project> result = projectDomainService.getAllProjects();

        // Assert
        assertEquals(2, result.size());
        verify(projectRepositoryPort).findAll();
    }

    // ==================== updateProjectStatus ====================

    @Test
    void should_update_project_status_when_project_exists() {
        // Arrange
        Project existing = buildProject(1L, "TaskPulse", "TP", "Desc", ProjectStatus.ACTIVE, 0);
        Project updated = buildProject(1L, "TaskPulse", "TP", "Desc", ProjectStatus.ARCHIVED, 0);

        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(existing));
        when(projectRepositoryPort.save(any(Project.class))).thenReturn(updated);

        // Act
        Project result = projectDomainService.updateProjectStatus(1L, ProjectStatus.ARCHIVED);

        // Assert
        assertEquals(ProjectStatus.ARCHIVED, result.getStatus());
        verify(projectRepositoryPort).save(any(Project.class));
    }

    @Test
    void should_throw_not_found_exception_when_updating_status_of_missing_project() {
        // Arrange
        when(projectRepositoryPort.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                ResourceNotFoundException.class,
                () -> projectDomainService.updateProjectStatus(99L, ProjectStatus.ARCHIVED)
        );
        verify(projectRepositoryPort, never()).save(any(Project.class));
    }

    // ==================== updateProject ====================

    @Test
    void should_update_project_when_id_exists_and_name_and_key_are_valid() {
        // Arrange
        Project existing = buildProject(1L, "Old Name", "TP", "Old Desc", ProjectStatus.ACTIVE, 1);
        UpdateProjectCommand command = new UpdateProjectCommand(
                1L,
                "New Name",
                "TP",
                "New Desc",
                ProjectStatus.ARCHIVED
        );
        Project saved = buildProject(1L, "New Name", "TP", "New Desc", ProjectStatus.ARCHIVED, 1);

        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(existing));
        when(projectRepositoryPort.existsByNameIgnoreCaseAndIdNot("New Name", 1L)).thenReturn(false);
        when(projectRepositoryPort.save(any(Project.class))).thenReturn(saved);

        // Act
        Project result = projectDomainService.updateProject(command);

        // Assert
        assertEquals("New Name", result.getName());
        assertEquals("TP", result.getKey());
        assertEquals("New Desc", result.getDescription());
        assertEquals(ProjectStatus.ARCHIVED, result.getStatus());
        verify(projectRepositoryPort).save(any(Project.class));
    }

    @Test
    void should_update_key_when_task_counter_is_zero_and_key_is_unique() {
        // Arrange
        Project existing = buildProject(1L, "TaskPulse", "TPC", "Desc", ProjectStatus.ACTIVE, 0);
        UpdateProjectCommand command = new UpdateProjectCommand(
                1L,
                "TaskPulse",
                "tp2",
                "Desc",
                ProjectStatus.ACTIVE
        );
        Project saved = buildProject(1L, "TaskPulse", "TP2", "Desc", ProjectStatus.ACTIVE, 0);

        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(existing));
        when(projectRepositoryPort.existsByNameIgnoreCaseAndIdNot("TaskPulse", 1L)).thenReturn(false);
        when(projectRepositoryPort.existsByKeyIgnoreCaseAndIdNot("TP2", 1L)).thenReturn(false);
        when(projectRepositoryPort.save(any(Project.class))).thenReturn(saved);

        // Act
        Project result = projectDomainService.updateProject(command);

        // Assert
        assertEquals("TP2", result.getKey());
        verify(projectRepositoryPort).save(any(Project.class));
    }

    @Test
    void should_throw_invalid_field_exception_and_not_modify_fields_when_changing_key_with_tasks() {
        // Arrange
        Project existing = buildProject(1L, "Old Name", "TPC", "Old Desc", ProjectStatus.ACTIVE, 3);
        UpdateProjectCommand command = new UpdateProjectCommand(
                1L,
                "New Name",
                "NEWKEY",
                "New Desc",
                ProjectStatus.ARCHIVED
        );

        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(existing));

        // Act & Assert
        assertThrows(
                InvalidFieldException.class,
                () -> projectDomainService.updateProject(command)
        );
        assertEquals("Old Name", existing.getName());
        assertEquals("TPC", existing.getKey());
        assertEquals("Old Desc", existing.getDescription());
        assertEquals(ProjectStatus.ACTIVE, existing.getStatus());
        verify(projectRepositoryPort, never()).save(any(Project.class));
    }

    @Test
    void should_throw_duplicate_exception_when_new_key_already_exists_on_update() {
        // Arrange
        Project existing = buildProject(1L, "TaskPulse", "TPC", "Desc", ProjectStatus.ACTIVE, 0);
        UpdateProjectCommand command = new UpdateProjectCommand(
                1L,
                "TaskPulse",
                "TAKEN",
                "Desc",
                ProjectStatus.ACTIVE
        );

        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(existing));
        when(projectRepositoryPort.existsByNameIgnoreCaseAndIdNot("TaskPulse", 1L)).thenReturn(false);
        when(projectRepositoryPort.existsByKeyIgnoreCaseAndIdNot("TAKEN", 1L)).thenReturn(true);

        // Act & Assert
        assertThrows(
                DuplicateResourceException.class,
                () -> projectDomainService.updateProject(command)
        );
        verify(projectRepositoryPort, never()).save(any(Project.class));
    }

    @Test
    void should_throw_duplicate_exception_when_updated_name_belongs_to_another_project() {
        // Arrange
        Project existing = buildProject(1L, "Old Name", "TP", "Desc", ProjectStatus.ACTIVE, 0);
        UpdateProjectCommand command = new UpdateProjectCommand(
                1L,
                "Taken Name",
                "TP",
                "Desc",
                ProjectStatus.ACTIVE
        );

        when(projectRepositoryPort.findById(1L)).thenReturn(Optional.of(existing));
        when(projectRepositoryPort.existsByNameIgnoreCaseAndIdNot("Taken Name", 1L)).thenReturn(true);

        // Act & Assert
        assertThrows(
                DuplicateResourceException.class,
                () -> projectDomainService.updateProject(command)
        );
        verify(projectRepositoryPort, never()).save(any(Project.class));
    }
}
