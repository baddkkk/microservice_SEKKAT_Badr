package com.badr.comptes.exceptions;

public class CompteNotFoundException extends RuntimeException {

    public CompteNotFoundException(Long id) {
        super("Compte introuvable avec l'identifiant " + id);
    }
}
