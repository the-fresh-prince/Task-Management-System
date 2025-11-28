package com.Tenig.TaskManagementSystem.Service;
import com.Tenig.TaskManagementSystem.Entity.Client;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.ClientRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.ClientResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.SearchClientDto;
import com.Tenig.TaskManagementSystem.Entity.mapper.ClientMapper;
import com.Tenig.TaskManagementSystem.Entity.mapper.SearchClientMapper;
import com.Tenig.TaskManagementSystem.Exceptions.ResourceNotFoundException;
import com.Tenig.TaskManagementSystem.Repository.ClientRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    private final ClientRepo clientRepo;

    public ClientService(ClientRepo clientRepo) {
        this.clientRepo = clientRepo;
    }

    public ClientResponse save(ClientRequest request) {
        Client client = ClientMapper.toEntity(request);
        client.setCreatedAt(LocalDate.now());
        client.setUpdatedAt(LocalDate.now());
        clientRepo.save(client);

        if (client.getId() == null) {
            throw new RuntimeException("Client not saved, check all fields are correct");
        }
        return ClientMapper.toResponse(client);
    }

    public List<ClientResponse> findAll()
    {
        List<Client> clients = clientRepo.findAll();
        return clients.stream()
                .map(ClientMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ClientResponse findById(Long id) {
        Client client = clientRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Client with ID " + id + " not found."));
        return ClientMapper.toResponse(client);
    }

    public void update(Long id, ClientRequest request) {
        Client client = clientRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client with ID " + id + " not found."));

        client.setContactPerson(request.getContactPerson());
        client.setEmail(request.getEmail());
        client.setPhone(request.getPhone());
        // Set any other fields you want to update
        client.setUpdatedAt(LocalDate.now());
        clientRepo.save(client);
    }

    public void delete(Long id) {
        findById(id);
        clientRepo.deleteById(id);
    }

    public List<Project> findClientProjects(Long id) {
        Client client = clientRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Client with id "+id+ " Not found"));
        List<Project> projects = client.getProjects();

        if (projects == null) {
            return Collections.emptyList();
        }

        return projects;
    }

    public List<SearchClientDto> searchClients(String companyName) {
        List<Client> clients = clientRepo.findByCompanyNameStartingWithIgnoreCase(companyName);
        return clients.stream()
                .map(SearchClientMapper::toDto)
                .collect(Collectors.toList());
    }
}
