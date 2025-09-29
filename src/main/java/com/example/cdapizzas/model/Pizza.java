package com.example.cdapizzas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Cette classe représente une pizza en base.
 * @Entity = table SQL pizzas.
 * Chaque pizza a un id, un nom et un prix.
 */
@Entity
@Table(name = "pizzas")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id auto-incrémenté en base
    private Integer id;

    private String nom;

    private Double prix;

    public Pizza() {
    }

    public Pizza(String nom, Double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    // Getters et setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "Pizza [id=" + id + ", nom=" + nom + ", prix=" + prix + "]";
    }
}