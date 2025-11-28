package com.Tenig.TaskManagementSystem.Entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "departments") // Ensure table name is explicitly set
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users;

    @OneToMany(mappedBy = "assigned_department", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Project> projects;


    public Department() {

    }

    public Department(int id, String name, List<User> users, List<Project> projects) {
        this.id = id;
        this.name = name;
        this.users = users;
        this.projects = projects;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
