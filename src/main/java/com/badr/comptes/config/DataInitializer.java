package com.badr.comptes.config;

import com.badr.comptes.entities.Compte;
import com.badr.comptes.enums.TypeCompte;
import com.badr.comptes.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Jeu de données de démonstration (désactivé avec le profil « test »).
 */
@Component
@Profile("!test")
public class DataInitializer implements CommandLineRunner {

    private final CompteRepository compteRepository;

    public DataInitializer(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Override
    public void run(String... args) {
        compteRepository.save(Compte.builder().solde(9500.0).type(TypeCompte.COURANT).dateCreation(LocalDate.now()).build());
        compteRepository.save(Compte.builder().solde(12000.0).type(TypeCompte.EPARGNE).dateCreation(LocalDate.now()).build());
        compteRepository.save(Compte.builder().solde(300.5).type(TypeCompte.COURANT).dateCreation(LocalDate.now()).build());
        compteRepository.findAll().forEach(System.out::println);
    }
}
