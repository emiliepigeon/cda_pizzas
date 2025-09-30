package com.example.cdapizzas.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cdapizzas.model.StatutCommande;
import com.example.cdapizzas.service.StatutCommandeService;

/**
 * Controller REST pour gérer les statuts de commande.
 * CRUD complet en JSON.
 */
@RestController
@RequestMapping("/statuts")
public class StatutCommandeController {

    @Autowired
    private StatutCommandeService statutCommandeService;

    // Liste des statuts
    @GetMapping
    public List<StatutCommande> getAllStatuts() {
        return statutCommandeService.getAllStatuts();
    }

    // Un statut par id
    @GetMapping("/{id}")
    public Optional<StatutCommande> getStatutById(@PathVariable Integer id) {
        return statutCommandeService.getStatutById(id);
    }

    // Création d'un nouveau statut
    @PostMapping
    public StatutCommande createStatut(@RequestBody StatutCommande statut) {
        return statutCommandeService.saveStatut(statut);
    }

    // Mise à jour d'un statut
    @PutMapping("/{id}")
    public StatutCommande updateStatut(@PathVariable Integer id, @RequestBody StatutCommande statut) {
        statut.setId(id);
        return statutCommandeService.saveStatut(statut);
    }

    // Suppression d'un statut
    @DeleteMapping("/{id}")
    public void deleteStatut(@PathVariable Integer id) {
        statutCommandeService.deleteStatut(id);
    }
}
