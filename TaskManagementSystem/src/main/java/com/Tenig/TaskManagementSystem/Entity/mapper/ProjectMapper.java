package com.Tenig.TaskManagementSystem.Entity.mapper;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.ProjectRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.ProjectResponse;

public class ProjectMapper {

    public static Project toEntity(ProjectRequest request){

        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setDeadline(request.getDeadline());
        project.setStatus(request.getStatus());
        project.setPriority(request.getPriority());
        return project;
    }

    public static ProjectResponse toDto(Project project){
        ProjectResponse response = new ProjectResponse();
        response.setId(project.getId());
        response.setName(project.getName());
        response.setDescription(project.getDescription());
        response.setStartDate(project.getStartDate());
        response.setEndDate(project.getEndDate());
        response.setDeadline(project.getDeadline());
        response.setStatus(project.getStatus());
        response.setPriority(project.getPriority());
        return response;
    }
}
