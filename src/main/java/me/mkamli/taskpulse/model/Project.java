package me.mkamli.taskpulse.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Projects")
@Builder
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false,length = 80)
    private String name;

    @Column(name = "project_key",unique = true, nullable = false,length = 10)
    private String key;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "project_statut",nullable = false,length = 20)
    private ProjectStatus status;

    @Column(name = "task_counter", nullable = false)
    private int taskCounter=0;

    public String nextTaskCode(){
        this.taskCounter++;
        return this.key+"-"+this.taskCounter;
    }
    public Boolean isActive(){
        return this.status == ProjectStatus.ACTIVE;
    }


}
