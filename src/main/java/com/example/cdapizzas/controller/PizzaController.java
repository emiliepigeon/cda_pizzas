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

import com.example.cdapizzas.model.Pizza;
import com.example.cdapizzas.service.PizzaService;

/**
 * Controller REST pour gérer les pizzas.
 * CRUD via API JSON.
 */
@RestController
@RequestMapping("/pizzas")
public class PizzaController {

    @Autowired
    private PizzaService pizzaService;

    // Liste de toutes les pizzas
    @GetMapping
    public List<Pizza> getAllPizzas() {
        return pizzaService.getAllPizzas();
    }

    // Une pizza par id
    @GetMapping("/{id}")
    public Optional<Pizza> getPizzaById(@PathVariable Integer id) {
        return pizzaService.getPizzaById(id);
    }

    // Création d'une pizza
    @PostMapping
    public Pizza createPizza(@RequestBody Pizza pizza) {
        return pizzaService.savePizza(pizza);
    }

    // Mise à jour d'une pizza
    @PutMapping("/{id}")
    public Pizza updatePizza(@PathVariable Integer id, @RequestBody Pizza pizza) {
        pizza.setId(id);
        return pizzaService.savePizza(pizza);
    }

    // Suppression d'une pizza
    @DeleteMapping("/{id}")
    public void deletePizza(@PathVariable Integer id) {
        pizzaService.deletePizza(id);
    }
}
