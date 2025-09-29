package com.example.cdapizzas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cdapizzas.model.Pizza;
import com.example.cdapizzas.repository.PizzaRepository;

/**
 * Service contenant la logique métier sur les pizzas.
 */
@Service
public class PizzaService {

    @Autowired
    private PizzaRepository pizzaRepository;

    // Je récupère la liste complète des pizzas
    public List<Pizza> getAllPizzas() {
        return pizzaRepository.findAll();
    }

    // Je récupère une pizza par son ID
    public Optional<Pizza> getPizzaById(Integer id) {
        return pizzaRepository.findById(id);
    }

    // Je crée ou modifie une pizza
    public Pizza savePizza(Pizza pizza) {
        return pizzaRepository.save(pizza);
    }

    // Je supprime une pizza par son ID
    public void deletePizza(Integer id) {
        pizzaRepository.deleteById(id);
    }
}