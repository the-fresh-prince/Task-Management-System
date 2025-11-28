package com.Tenig.TaskManagementSystem.Entity.dto;

public class ClientRequest {

    private String contactPerson;

    private String email;

    private String phone;

    private String companyName;

    private String address;

    public ClientRequest() {
    }

    public ClientRequest(String contactPerson, String email, String phone, String companyName, String address) {
        this.contactPerson = contactPerson;
        this.email = email;
        this.phone = phone;
        this.companyName = companyName;
        this.address = address;
    }


    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
