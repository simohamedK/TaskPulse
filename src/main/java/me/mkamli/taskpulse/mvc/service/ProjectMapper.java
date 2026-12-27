package me.mkamli.taskpulse.service;

import me.mkamli.taskpulse.mvc.dto.ProjectRequestDto;
import me.mkamli.taskpulse.mvc.dto.ProjectResponseDto;
import me.mkamli.taskpulse.model.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    public Project toEntity(ProjectRequestDto request) {
        Project project = new Project();
        project.setName(request.name().trim());
        project.setKey(request.key().trim().toUpperCase());
        project.setDescription(
                request.description() != null ? request.description().trim() : null
        );
        return project;
    }

    public ProjectResponseDto toResponseDto(Project project) {
        return new ProjectResponseDto(
                project.getId(),
                project.getName(),
                project.getKey(),
                project.getDescription(),
                project.getStatus(),
                project.getTaskCounter()
        );
    }
}