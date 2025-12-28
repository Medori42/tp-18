package com.medori42.clientservice.controller;

import com.medori42.clientservice.model.Client;
import com.medori42.clientservice.repository.ClientRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST Controller for managing Client resources.
 *
 * @author Medori42
 */
@RestController
public class ClientController {

    private final ClientRepository clientRepository;

    /**
     * Constructor for ClientController.
     *
     * @param clientRepository the client repository
     */
    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    /**
     * Retrieves all clients.
     *
     * @return list of clients
     */
    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /**
     * Retrieves a client by ID.
     *
     * @param id the client ID
     * @return the client
     * @throws Exception if client not found
     */
    @GetMapping("/client/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id)
                .orElseThrow(() -> new Exception("Client not found"));
    }
}
