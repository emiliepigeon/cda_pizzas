package com.example.cdapizzas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cdapizzas.model.StatutCommande;

/**
 * Interface pour accéder aux statuts de commande en base.
 */
@Repository
public interface StatutCommandeRepository extends JpaRepository<StatutCommande, Integer> {
}