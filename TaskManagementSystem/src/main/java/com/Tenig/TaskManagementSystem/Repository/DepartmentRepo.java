package com.Tenig.TaskManagementSystem.Repository;

import com.Tenig.TaskManagementSystem.Entity.Department;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
     List<Department> findAll();

     @Query("SELECT u FROM User u WHERE u.department.id = :id")
     List<User> findAllUsersByDepartmentId(@Param("id") Long id);

     @Query("SELECT p FROM Project p WHERE p.assigned_department.id = :id")
     List<Project> findAllProjectsByDepartmentId(@Param("id") Long id);
}

