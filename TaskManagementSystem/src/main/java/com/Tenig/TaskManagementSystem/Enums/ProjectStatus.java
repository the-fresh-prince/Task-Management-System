package com.Tenig.TaskManagementSystem.Enums;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProjectStatus {
    OPEN, IN_PROGRESS, ON_HOLD,DESTROYED, COMPLETED;

    @JsonCreator
    public static ProjectStatus fromString(String projectStatus) {
        try {
            return ProjectStatus.valueOf(projectStatus.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid projectStatus: " + projectStatus);
        }
    }

    @JsonValue
    public String getProjectStatus() {
        return this.name();
    }
}
