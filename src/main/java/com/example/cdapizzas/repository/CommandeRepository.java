package com.example.cdapizzas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cdapizzas.model.Commande;

/**
 * Repository pour exécuter les opérations CRUD sur Commande.
 */
@Repository
public interface CommandeRepository extends JpaRepository<Commande, Integer> {
}