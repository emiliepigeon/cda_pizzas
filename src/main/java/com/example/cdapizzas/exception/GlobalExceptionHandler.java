package com.example.cdapizzas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Cette classe permet de gérer globalement toutes les exceptions
 * non traitées dans l'application.
 * Elle intercepte les exceptions et renvoie un message clair.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Gère toutes les exceptions génériques non prévues.
     * @param e l'exception levée
     * @return un message avec statut 500 INTERNAL SERVER ERROR
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception e) {
        // Ici tu peux ajouter un logger pour enregistrer les erreurs
        return new ResponseEntity<>("Erreur interne : " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}