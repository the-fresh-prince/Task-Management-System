package com.Tenig.TaskManagementSystem.Repository;
import com.Tenig.TaskManagementSystem.Entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepo extends JpaRepository<Client, Long> {
    Optional<Client> findById(Long id);
    void deleteById(Long id);
    List<Client> findAll();

    List<Client> findByCompanyNameStartingWithIgnoreCase(String companyName);
}
