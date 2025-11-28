package com.Tenig.TaskManagementSystem.Controller;
import com.Tenig.TaskManagementSystem.Entity.Client;
import com.Tenig.TaskManagementSystem.Entity.Project;
import com.Tenig.TaskManagementSystem.Entity.dto.ClientRequest;
import com.Tenig.TaskManagementSystem.Entity.dto.ClientResponse;
import com.Tenig.TaskManagementSystem.Entity.dto.SearchClientDto;
import com.Tenig.TaskManagementSystem.Service.ClientService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping("/save")
    public ResponseEntity<ClientResponse> saveClient(@RequestBody ClientRequest client) {
        return new ResponseEntity<>( clientService.save(client),HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClientResponse>> getClients() {
        return ResponseEntity.ok(clientService.findAll());
    }
    @GetMapping("/search")
    public ResponseEntity<List<SearchClientDto>> searchClients(@RequestParam("companyName") String companyName) {
        return ResponseEntity.ok(clientService.searchClients(companyName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> getClientById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<HttpStatus> updateClient(@PathVariable Long id, @RequestBody ClientRequest client) {
        clientService.update(id,client);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deleteClient(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @GetMapping("/{id}/projects")
    public ResponseEntity<List<Project>> clientProjects(@PathVariable Long id){
        return ResponseEntity.ok(clientService.findClientProjects(id));
   }
}
