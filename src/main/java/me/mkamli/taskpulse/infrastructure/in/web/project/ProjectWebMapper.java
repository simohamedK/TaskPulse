package me.mkamli.taskpulse.infrastructure.in.web.project;
import me.mkamli.taskpulse.domain.project.model.Project;
import me.mkamli.taskpulse.domain.project.port.in.CreateProjectUseCase.CreateProjectCommand;
import me.mkamli.taskpulse.domain.project.port.in.UpdateProjectUseCase.UpdateProjectCommand;
import org.springframework.stereotype.Component;

@Component
public class ProjectWebMapper {

    public CreateProjectCommand toCreateCommand(CreateProjectRequest request) {
        return new CreateProjectCommand(
                request.name(),
                request.key(),
                request.description()
        );
    }

    public UpdateProjectCommand toUpdateCommand(Long id, UpdateProjectRequest request) {
        return new UpdateProjectCommand(
                id,
                request.name(),
                request.key(),
                request.description(),
                request.status()
        );
    }

    public ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getKey(),
                project.getDescription(),
                project.getStatus(),
                project.getTaskCounter()
        );
    }

}
