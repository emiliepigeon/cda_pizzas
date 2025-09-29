package com.example.cdapizzas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cdapizzas.model.Client;
import com.example.cdapizzas.repository.ClientRepository;

/**
 * Service pour gérer la logique métier autour des clients.
 * Je mets ici des méthodes pour récupérer, créer et modifier des clients.
 */
@Service
public class ClientService {

    // J'injecte automatiquement le repository pour accéder à la base de données
    @Autowired
    private ClientRepository clientRepository;

    // Je récupère tous les clients stockés en base
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // Je récupère un client spécifique par son id
    public Optional<Client> getClientById(Integer id) {
        return clientRepository.findById(id);
    }

    // Je crée ou modifie un client en base
    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    // Je supprime un client par son id
    public void deleteClient(Integer id) {
        clientRepository.deleteById(id);
    }
}