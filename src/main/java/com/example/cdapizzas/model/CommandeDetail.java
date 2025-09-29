package com.example.cdapizzas.model;

import jakarta.persistence.*;

/**
 * Cette classe représente le détail d'une commande,
 * c'est-à-dire chaque pizza et sa quantité dans une commande donnée.
 */
@Entity
@Table(name = "commande_details")
public class CommandeDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Plusieurs détails peuvent appartenir à une même commande (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "commande_id")
    private Commande commande;

    // Plusieurs détails peuvent référencer la même pizza (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "pizza_id")
    private Pizza pizza;

    private Integer quantite;

    public CommandeDetail() {
    }

    public CommandeDetail(Commande commande, Pizza pizza, Integer quantite) {
        this.commande = commande;
        this.pizza = pizza;
        this.quantite = quantite;
    }

    // Getters et setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }
}