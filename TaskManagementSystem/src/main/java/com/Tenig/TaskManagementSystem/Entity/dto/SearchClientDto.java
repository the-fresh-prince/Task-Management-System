package com.Tenig.TaskManagementSystem.Entity.dto;

public class SearchClientDto {
    private long id;
    private String CompanyName;

    public SearchClientDto() {
    }
    public SearchClientDto(int id, String companyName) {
        this.id = id;
        CompanyName = companyName;
    }

    public String getCompanyName() {
        return CompanyName;
    }

    public void setCompanyName(String companyName) {
        CompanyName = companyName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
