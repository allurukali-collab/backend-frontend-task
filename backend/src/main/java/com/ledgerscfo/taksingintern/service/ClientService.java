package com.ledgerscfo.taksingintern.service;

import com.ledgerscfo.taksingintern.dto.ClientResponse;
import com.ledgerscfo.taksingintern.entity.Client;
import com.ledgerscfo.taksingintern.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<ClientResponse> getAllClients() {
        return clientRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public Client getClientById(Long clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new com.ledgerscfo.taksingintern.exception.ResourceNotFoundException("Client not found with id: " + clientId));
    }

    private ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getCompanyName(),
                client.getCountry(),
                client.getEntityType()
        );
    }
}
