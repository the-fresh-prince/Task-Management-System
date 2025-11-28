package com.Tenig.TaskManagementSystem.Entity.dto;

import com.Tenig.TaskManagementSystem.Enums.ProjectStatus;

public class UserTasksResponse {

    private String jobName;
    private ProjectStatus taskStatus;

    public UserTasksResponse() {
    }

    public UserTasksResponse(String jobName, ProjectStatus taskStatus) {
        this.jobName = jobName;
        this.taskStatus = taskStatus;
    }
    public String getJobName() {
        return jobName;
    }
    public void setJobName(String jobName) {
        this.jobName = jobName;
    }
    public ProjectStatus getTaskStatus() {
        return taskStatus;
    }
    public void setTaskStatus(ProjectStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

}
