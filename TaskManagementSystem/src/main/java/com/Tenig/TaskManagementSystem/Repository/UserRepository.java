package com.Tenig.TaskManagementSystem.Repository;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.Task;
import com.Tenig.TaskManagementSystem.Entity.User;
import com.Tenig.TaskManagementSystem.Entity.dto.TaskUserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
    Boolean existsByNationalID(String nationalID);

    @Override
    void deleteById(Long id);
    Page<User> findAll(Pageable pageable);

    @Query("SELECT t FROM Task t WHERE t.assignedTo.id = :id")
    List<Task> findAllTasksByUserId(@Param("id") Long id);

    @Query("SELECT p FROM Project p JOIN p.users_assigned u WHERE u.id = :id")
    Project findProjectByUserId(@Param("id") Long id);

    @Query("SELECT t FROM Task t WHERE t.assignedTo.id = :id")
    List<TaskUserResponse> findUsersByTaskId(long taskId);

    List<User> findByNameStartingWithIgnoreCase(String name);

    List<User> findByAssignedProject(Project project);
}
