package com.example.cdapizzas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cdapizzas.model.Commande;
import com.example.cdapizzas.repository.CommandeRepository;

/**
 * Service pour gérer les opérations sur les commandes.
 * L'annotation @Transactional permet la gestion des transactions JPA.
 */
@Service
@Transactional
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    // Récupérer toutes les commandes
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    // Récupérer une commande par son id
    public Optional<Commande> getCommandeById(Integer id) {
        return commandeRepository.findById(id);
    }

    // Enregistrer ou mettre à jour une commande
    public Commande saveCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    // Supprimer une commande par son id
    public void deleteCommande(Integer id) {
        commandeRepository.deleteById(id);
    }
}
