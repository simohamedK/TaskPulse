package me.mkamli.taskpulse.model;

import lombok.Getter;
import lombok.Setter;
import me.mkamli.taskpulse.dto.ProjectStatus;

@Getter
@Setter

public class Project {
    private int id;
    private String name;
    private String key;
    private String description;
    private ProjectStatus status;

    public Project() {
    }

    public Project(int id, String name, String key, String description, ProjectStatus status) {
        this.id = id;
        this.name = name;
        this.key = key;
        this.description = description;
        this.status = status;
    }


}
