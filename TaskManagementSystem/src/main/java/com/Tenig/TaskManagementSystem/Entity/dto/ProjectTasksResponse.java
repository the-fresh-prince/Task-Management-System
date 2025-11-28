package com.Tenig.TaskManagementSystem.Entity.dto;

public class ProjectTasksResponse {
    private int taskid;
    private String taskName;

    public ProjectTasksResponse() {
    }
    public ProjectTasksResponse(int taskid, String taskName) {
        this.taskid = taskid;
        this.taskName = taskName;
    }

    public int getTaskid() {
        return taskid;
    }

    public void setTaskid(int taskid) {
        this.taskid = taskid;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }
}
