package com.example.cdapizzas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.cdapizzas.model.Pizza;
import com.example.cdapizzas.service.PizzaService;

/**
 * Contrôleur web pour gérer les pizzas.
 */
@Controller
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    // Affiche la liste des pizzas sur /pizzas
    @GetMapping("/pizzas")
    public String afficherPizzas(Model model) {
        List<Pizza> pizzas = pizzaService.getAllPizzas();
        model.addAttribute("pizzas", pizzas);
        return "listePizzas"; // Nom du template Thymeleaf correspondant
    }
}