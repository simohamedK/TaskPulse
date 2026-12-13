package me.mkamli.taskpulse.infrastructure.configuration;

import me.mkamli.taskpulse.domain.project.port.out.ProjectRepositoryPort;
import me.mkamli.taskpulse.domain.project.service.ProjectDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public ProjectDomainService projectDomainService(ProjectRepositoryPort projectRepositoryPort) {
        return new ProjectDomainService(projectRepositoryPort);
    }
}
