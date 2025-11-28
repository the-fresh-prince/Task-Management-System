package com.Tenig.TaskManagementSystem.Entity.mapper;
import com.Tenig.TaskManagementSystem.Entity.Client;
import com.Tenig.TaskManagementSystem.Entity.dto.ClientRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.ClientResponse;

public class ClientMapper {

    public static Client toEntity(ClientRequest request) {
        Client client = new Client();
        client.setContactPerson(request.getContactPerson());
        client.setEmail(request.getEmail());
        client.setPhone(request.getPhone());
        client.setCompanyName(request.getCompanyName());
        client.setAddress(request.getAddress());
      return client;
    }

    public static ClientResponse toResponse(Client client) {
        ClientResponse response = new ClientResponse();
        response.setId(client.getId());
        response.setContactPerson(client.getContactPerson());
        response.setEmail(client.getEmail());
        response.setPhone(client.getPhone());
        response.setCompanyName(client.getCompanyName());
        response.setAddress(client.getAddress());
        response.setProjects(client.getProjects());
        return response;
    }
}
