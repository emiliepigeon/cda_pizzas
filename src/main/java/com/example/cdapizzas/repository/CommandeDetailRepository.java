package com.example.cdapizzas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cdapizzas.model.CommandeDetail;

/**
 * Repository pour accéder aux détails de commande.
 */
@Repository
public interface CommandeDetailRepository extends JpaRepository<CommandeDetail, Integer> {
}