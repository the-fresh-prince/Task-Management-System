package com.Tenig.TaskManagementSystem.Enums;

import com.Tenig.TaskManagementSystem.Entity.Project;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProjectPriority {
    LOW, MEDIUM, HIGH;

    @JsonCreator
    public static ProjectPriority fromString(String projectPriority) {
        try {
            return ProjectPriority.valueOf(projectPriority.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid projectPriority: " + projectPriority);
        }
    }

    @JsonValue
    public String getProjectPriority() {
        return this.name();
    }
}
