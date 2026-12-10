package me.mkamli.taskpulse.service;

import me.mkamli.taskpulse.dto.ProjectRequestDto;
import me.mkamli.taskpulse.dto.ProjectResponseDto;
import me.mkamli.taskpulse.dto.UpdateProjectDto;
import me.mkamli.taskpulse.model.Project;
import me.mkamli.taskpulse.model.ProjectStatus;
import me.mkamli.taskpulse.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectService(ProjectRepository projectRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    @Transactional
    public ProjectResponseDto createProject(ProjectRequestDto projectRequest) {

        String normalizedName = projectRequest.name().trim();
        String normalizedKey = projectRequest.key().trim().toUpperCase();

        if(projectRepository.existsByNameIgnoreCase(normalizedName)){
            throw new IllegalArgumentException(normalizedName + " already exists");
        }
        if(projectRepository.existsByKey(normalizedKey)){
            throw new IllegalArgumentException(normalizedKey + " already exists");
        }

        Project projectSaved = projectRepository.save(projectMapper.toEntity(projectRequest));
        return projectMapper.toResponseDto(projectSaved);
    }

    public ProjectResponseDto getProjectById(Long id){
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No such project by id : " + id));

        return projectMapper.toResponseDto(project);
    }

    public ProjectResponseDto getProjectByKey(String key){
        Project project = projectRepository.findByKey(key.trim().toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("No such project by key : " + key));

        return projectMapper.toResponseDto(project);
    }

    public List<ProjectResponseDto> getAllProjects(){
        return projectRepository.findAll()
                .stream()
                .map(projectMapper::toResponseDto)// .map(project -> projectMapper.toResponseDto(project))
                .toList();
    }

    @Transactional
    public ProjectResponseDto updateProject(UpdateProjectDto updateProjectDto) {
        Project oldProject = projectRepository.findById(updateProjectDto.id())
                .orElseThrow(() -> new IllegalArgumentException("No such project by id : " + updateProjectDto.id()));

        oldProject.setName(updateProjectDto.name().trim());
        oldProject.setDescription(
                updateProjectDto.description() != null ? updateProjectDto.description().trim() : null
        );
        oldProject.setStatus(updateProjectDto.status());

        return projectMapper.toResponseDto(oldProject);
    }

    @Transactional
    public ProjectResponseDto updateStatusProject(Long id, ProjectStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }

        Project oldProject = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No such project by id : " + id));

        if (oldProject.getStatus() == status) {
            throw new IllegalArgumentException("Project already has status : " + status);
        }

        oldProject.setStatus(status);
        return projectMapper.toResponseDto(oldProject);
    }

    @Transactional
    public void deleteProjectById(Long id){
        Project oldProject = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No such project by id : " + id));
        projectRepository.deleteById(id);
    }

}
