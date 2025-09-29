package com.example.cdapizzas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.cdapizzas.model.Client;
import com.example.cdapizzas.service.ClientService;

/**
 * Contrôleur pour gérer les requêtes liées aux clients.
 * Je prépare les données et les transmet aux vues Thymeleaf.
 */
@Controller
public class ClientController {

    @Autowired
    private ClientService clientService;

    /**
     * Méthode appelée sur /clients affichant la liste des clients.
     * Je remplis le modèle avec la liste de tous les clients.
     */
    @GetMapping("/clients")
    public String afficherClients(Model model) {
        List<Client> clients = clientService.getAllClients();
        model.addAttribute("clients", clients);
        return "listeClients"; // nom du template Thymeleaf à afficher
    }
}