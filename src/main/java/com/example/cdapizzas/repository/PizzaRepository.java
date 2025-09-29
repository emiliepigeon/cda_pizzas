package com.example.cdapizzas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cdapizzas.model.Pizza;

/**
 * Interface pour gérer l'accès aux données pizzas.
 */
@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Integer> {
    // Je peux ajouter des méthodes personnalisées si besoin
}