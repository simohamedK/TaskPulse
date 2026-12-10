package me.mkamli.taskpulse.domain.task.model;


import me.mkamli.taskpulse.domain.project.model.Project;

import java.time.Instant;
import java.time.LocalDate;

public class Task {
    private Long id;
    private String code;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private String blockedReason;
    private LocalDate dueDate;
    private Instant createdAt;
    private Instant updatedAt;
    private Project project;

    /*protected void onCreate(){
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        if(this.status == null){
            this.status = TaskStatus.TODO;
        }
    }

    protected void onUpdate(){
        this.updatedAt = Instant.now();
    }
*/
}
