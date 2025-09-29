// package com.example.cdapizzas;
package com.example.cdapizzas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Cette classe représente un client dans ma base de données.
 * Chaque client a un id unique, un nom et un pseudo (facultatif).
 * 
 * @Entity indique que cette classe est une table en base.
 * @Table permet de préciser le nom de la table (optionnel si même que la classe).
 */
@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // L'id est auto-généré par la base
    private Integer id;

    private String nom;

    private String pseudo;

    // Constructeur sans argument obligatoire pour JPA
    public Client() {
    }

    // Constructeur avec paramètres pour simplifier la création d'objet
    public Client(String nom, String pseudo) {
        this.nom = nom;
        this.pseudo = pseudo;
    }

    // Getters et Setters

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

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    // Optionnel : méthode toString pour afficher facilement un client dans les logs
    @Override
    public String toString() {
        return "Client [id=" + id + ", nom=" + nom + ", pseudo=" + pseudo + "]";
    }
}