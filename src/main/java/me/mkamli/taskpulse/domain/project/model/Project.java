package me.mkamli.taskpulse.domain.project.model;


public class Project {

    private Long id;
    private String name;
    private String key;
    private String description;
    private ProjectStatus status =  ProjectStatus.ACTIVE;
    private int taskCounter=0;

    public Project() {
    }

    public Project(Long id, String name, String key, String description, ProjectStatus status, int taskCounter) {
        this.id = id;
        this.name = name;
        this.key = key;
        this.description = description;
        this.status = status;
        this.taskCounter = taskCounter;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public int getTaskCounter() {
        return taskCounter;
    }

    public void setTaskCounter(int taskCounter) {
        this.taskCounter = taskCounter;
    }




    public String nextTaskCode(){
        this.taskCounter++;
        return this.key+"-"+this.taskCounter;
    }

    public boolean isActive(){
        return this.status == ProjectStatus.ACTIVE;
    }
}
