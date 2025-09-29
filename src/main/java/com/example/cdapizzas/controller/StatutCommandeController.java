package com.example.cdapizzas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.cdapizzas.model.StatutCommande;
import com.example.cdapizzas.service.StatutCommandeService;

/**
 * Contrôleur pour gérer les statuts de commandes.
 */
@Controller
public class StatutCommandeController {

    @Autowired
    private StatutCommandeService statutCommandeService;

    @GetMapping("/statuts")
    public String afficherStatuts(Model model) {
        List<StatutCommande> statuts = statutCommandeService.getAllStatuts();
        model.addAttribute("statuts", statuts);
        return "listeStatuts"; // Template Thymeleaf à créer pour afficher cette liste
    }
}