package com.example.cdapizzas.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "commandes")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    private LocalDateTime dateCommande;

    private Double montant;

    @ManyToOne
    @JoinColumn(name = "statut_id")
    private StatutCommande statut;

    @OneToMany(mappedBy = "commande")
    private List<CommandeDetail> details;

    // Constructeurs sans et avec arguments

    public Commande() {}

    public Commande(Client client, LocalDateTime dateCommande, Double montant, StatutCommande statut) {
        this.client = client;
        this.dateCommande = dateCommande;
        this.montant = montant;
        this.statut = statut;
    }

    // Getters/setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public LocalDateTime getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; }

    public Double getMontant() { return montant; }
    public void setMontant(Double montant) { this.montant = montant; }

    public StatutCommande getStatut() { return statut; }
    public void setStatut(StatutCommande statut) { this.statut = statut; }

    public List<CommandeDetail> getDetails() { return details; }
    public void setDetails(List<CommandeDetail> details) { this.details = details; }
}