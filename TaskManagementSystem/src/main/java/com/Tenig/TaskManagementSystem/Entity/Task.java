package com.Tenig.TaskManagementSystem.Entity;
import com.Tenig.TaskManagementSystem.Enums.ProjectPriority;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int jobID;

    @Column(nullable = false)
    private String jobName;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = true)
    private Project project;

    @ManyToOne
    @JoinColumn(name = "assigned_to_user_id", nullable = true)
    private User assignedTo;

    private String description;

    @Enumerated(EnumType.STRING)
    private ProjectStatus taskStatus;

    @Enumerated(EnumType.STRING)
    private ProjectPriority taskPriority;

    private LocalDate expectedTime;
    private LocalDate startDate;
    private LocalDate endDate;

    // Default constructor (required by JPA)
    public Task() {}

    public Task(int jobID, String jobName, Project project, User assignedTo, String description, ProjectStatus taskStatus, ProjectPriority taskPriority, LocalDate expectedTime, LocalDate startDate, LocalDate endDate) {
        this.jobID = jobID;
        this.jobName = jobName;
        this.project = project;
         this.assignedTo = assignedTo;
        this.description = description;
        this.taskStatus = taskStatus;
        this.taskPriority = taskPriority;
        this.expectedTime = expectedTime;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters and Setters
    public int getJobID() {
        return jobID;
    }

    public void setJobID(int jobID) {
        this.jobID = jobID;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectPriority getTaskPriority() {
        return taskPriority;
    }

    public void setTaskPriority(ProjectPriority taskPriority) {
        this.taskPriority = taskPriority;
    }

    public ProjectStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(ProjectStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public LocalDate getExpectedTime() {
        return expectedTime;
    }

    public void setExpectedTime(LocalDate expectedTime) {
        this.expectedTime = expectedTime;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
