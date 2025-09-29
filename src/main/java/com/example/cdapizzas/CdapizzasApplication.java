package com.example.cdapizzas;

// J'importe les classes nécessaires pour démarrer Spring Boot
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Cette classe est le point d'entrée principal de mon application Spring Boot.
 * L'annotation @SpringBootApplication signifie que :
 *  - je veux que Spring configure automatiquement mon application,
 *  - Spring va chercher les autres composants dans ce package et ses sous-packages,
 *  - elle regroupe plusieurs annotations importantes (comme @EnableAutoConfiguration).
 */
@SpringBootApplication
public class CdapizzasApplication {

    /**
     * Méthode main, c'est ici que mon application Java démarre.
     * J'appelle SpringApplication.run pour lancer le contexte Spring,
     * qui va tout initialiser et démarrer mon application web.
     */
    public static void main(String[] args) {
        SpringApplication.run(CdapizzasApplication.class, args);
    }

}
