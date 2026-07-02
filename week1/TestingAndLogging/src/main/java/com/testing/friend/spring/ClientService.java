package com.testing.friend.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.NoSuchElementException;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Client not found with id: " + id));
    }

    public Client saveClient(Client client) {
        if (client == null || client.getId() == null) {
            throw new IllegalArgumentException("Invalid client details");
        }
        return clientRepository.save(client);
    }
}
