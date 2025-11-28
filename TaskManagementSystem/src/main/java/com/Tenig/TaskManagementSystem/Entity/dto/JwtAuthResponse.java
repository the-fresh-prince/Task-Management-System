package com.Tenig.TaskManagementSystem.Entity.dto;

public class JwtAuthResponse {
    private String accessToken;

    public JwtAuthResponse() {
    }

    public JwtAuthResponse(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
