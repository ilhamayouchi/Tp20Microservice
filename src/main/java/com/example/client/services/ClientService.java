package com.example.client.services;

import com.example.client.entities.Client;
import com.example.client.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    /** Récupère tous les clients */
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /** Récupère un client par son identifiant, sinon lève une exception */
    public Client findById(Long id) throws Exception {
        return clientRepository.findById(id)
                .orElseThrow(() -> new Exception("Client non trouvé avec l'ID: " + id));
    }

    /** Ajoute un nouveau client */
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }
}
