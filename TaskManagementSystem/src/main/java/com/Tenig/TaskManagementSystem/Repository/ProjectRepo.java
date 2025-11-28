package com.Tenig.TaskManagementSystem.Repository;
import com.Tenig.TaskManagementSystem.Entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepo extends JpaRepository<Project,Long> {
    List<Project> findAll();

    List<Project> findByNameStartingWithIgnoreCase(String name);
}
