package com.Tenig.TaskManagementSystem.Entity.mapper;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.SearchProjectDto;

public class SearchProjectMapper {

    public static SearchProjectDto toDto(Project project) {
        SearchProjectDto dto = new SearchProjectDto();
        dto.setId(project.getId());
        dto.setName(project.getName());
        return dto;
    }
}
