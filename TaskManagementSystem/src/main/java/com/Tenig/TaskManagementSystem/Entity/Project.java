package com.Tenig.TaskManagementSystem.Entity;
import com.Tenig.TaskManagementSystem.Enums.ProjectPriority;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;
    private String description;

    @OneToMany(mappedBy = "assignedProject", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users_assigned;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status;

    @Enumerated(EnumType.STRING)
    private ProjectPriority priority;

    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate deadline;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Task> tasks;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department assigned_department;


    public Project() {
    }

    public Project(Long id, String name, String description, List<User> users_assigned, ProjectStatus status, ProjectPriority priority, LocalDate startDate, LocalDate endDate, LocalDate deadline, Client client, List<Task> tasks, Department assigned_department) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.users_assigned = users_assigned;
        this.status = status;
        this.priority = priority;
        this.startDate = startDate;
        this.endDate = endDate;
        this.deadline = deadline;
        this.client = client;
        this.tasks = tasks;
        this.assigned_department = assigned_department;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<User> getUsers_assigned() {
        return users_assigned;
    }

    public void setUsers_assigned(User users_assigned) {
        this.users_assigned = (List<User>) users_assigned;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public ProjectPriority getPriority() {
        return priority;
    }

    public void setPriority(ProjectPriority priority) {
        this.priority = priority;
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

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(Task tasks) {
        this.tasks = (List<Task>) tasks;
    }

    public Department getAssigned_department() {
        return assigned_department;
    }

    public void setAssigned_department(Department assigned_department) {
        this.assigned_department = assigned_department;
    }
}
