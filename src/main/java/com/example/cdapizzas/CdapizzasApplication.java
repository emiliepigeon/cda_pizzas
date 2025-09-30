package com.example.cdapizzas;

// Import des classes nécessaires pour démarrer une application Spring Boot
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal de l'application Spring Boot.
 * @SpringBootApplication indique que cette classe :
 *  - active la configuration automatique,
 *  - initialise les beans dans ce package et sous-packages,
 *  - regroupe plusieurs annotations comme @EnableAutoConfiguration, @ComponentScan, etc.
 */
@SpringBootApplication
public class CdapizzasApplication {

    /**
     * Méthode main (point d'entrée Java).
     * SpringApplication.run démarre le contexte Spring (IoC container)
     * et lance le serveur web embarqué (Tomcat par défaut).
     */
    public static void main(String[] args) {
        SpringApplication.run(CdapizzasApplication.class, args);
    }
}
