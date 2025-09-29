package com.example.cdapizzas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cdapizzas.model.Client;

/**
 * Interface pour accéder aux données clients en base.
 * JpaRepository fournit les opérations CRUD sans codage supplémentaire.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {
    // Ici, je peux ajouter des méthodes personnalisées si besoin,// par exemple : List<Client> findByNom(String nom);
}