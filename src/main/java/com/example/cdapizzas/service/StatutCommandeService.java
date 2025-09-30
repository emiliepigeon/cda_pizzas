package com.example.cdapizzas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cdapizzas.model.StatutCommande;
import com.example.cdapizzas.repository.StatutCommandeRepository;

/**
 * Service pour gérer les statuts de commande.
 */
@Service
@Transactional
public class StatutCommandeService {

    @Autowired
    private StatutCommandeRepository statutCommandeRepository;

    public List<StatutCommande> getAllStatuts() {
        return statutCommandeRepository.findAll();
    }

    public Optional<StatutCommande> getStatutById(Integer id) {
        return statutCommandeRepository.findById(id);
    }

    public StatutCommande saveStatut(StatutCommande statut) {
        return statutCommandeRepository.save(statut);
    }

    public void deleteStatut(Integer id) {
        statutCommandeRepository.deleteById(id);
    }
}
