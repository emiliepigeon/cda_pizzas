package com.example.cdapizzas.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

*/**
 * Cette classe représente une commande passée par un client.
 * Elle contient les détails sur le client, la date, le montant et le statut.
 */*
@Entity
@Table(name = "commandes")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    *// Un client peut avoir plusieurs commandes (relation ManyToOne)*
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private LocalDateTime dateCommande;

    private Double montant;

    *// Enumération du statut sous forme d'un string (ex: PAYER, PREPARATION, etc.)*
    @Enumerated(EnumType.STRING)
    private EtatCommande etat;

    *// Pour stocker tous les détails (pizzas) liés à cette commande (OneToMany)*
    @OneToMany(mappedBy = "commande")
    private List<CommandeDetail> details;

    *// Constructeurs sans et avec paramètres*
    public Commande() {
    }

    public Commande(Client client, LocalDateTime dateCommande, Double montant, EtatCommande etat) {
        this.client = client;
        this.dateCommande = dateCommande;
        this.montant = montant;
        this.etat = etat;
    }

    *// Getters et Setters*

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public EtatCommande getEtat() {
        return etat;
    }

    public void setEtat(EtatCommande etat) {
        this.etat = etat;
    }

    public List<CommandeDetail> getDetails() {
        return details;
    }

    public void setDetails(List<CommandeDetail> details) {
        this.details = details;
    }
}`
