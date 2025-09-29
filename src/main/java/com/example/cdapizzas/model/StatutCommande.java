package com.example.cdapizzas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Cette classe représente un statut de commande (ex : Payée, En préparation).
 * Chaque statut a un id unique, un code (court) et un libellé descriptif.
 */
@Entity
@Table(name = "statuts_commande")
public class StatutCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String code;

    private String libelle;

    public StatutCommande() {
    }

    public StatutCommande(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    // Getters et setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return "StatutCommande [id=" + id + ", code=" + code + ", libelle=" + libelle + "]";
    }
}