package com.Tenig.TaskManagementSystem.Repository;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepo extends JpaRepository<Task, Long> {

    List<Task> findAll();

    List<Task> findByProject(Project project);

    Long countByTaskStatus(ProjectStatus taskStatus);
}

