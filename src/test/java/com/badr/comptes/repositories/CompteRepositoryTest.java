package com.badr.comptes.repositories;

import com.badr.comptes.entities.Compte;
import com.badr.comptes.enums.TypeCompte;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test de la couche DAO (H2 en mémoire).
 */
@DataJpaTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @BeforeEach
    void init() {
        compteRepository.deleteAll();
        compteRepository.save(Compte.builder().solde(1000.0).type(TypeCompte.COURANT).build());
        compteRepository.save(Compte.builder().solde(2000.0).type(TypeCompte.EPARGNE).build());
        compteRepository.save(Compte.builder().solde(3000.0).type(TypeCompte.COURANT).build());
    }

    @Test
    void findAll_retourneTousLesComptes() {
        assertThat(compteRepository.findAll()).hasSize(3);
    }

    @Test
    void save_generaIdEtDateCreation() {
        Compte c = compteRepository.save(Compte.builder().solde(50.0).type(TypeCompte.EPARGNE).build());
        assertThat(c.getId()).isNotNull();
        assertThat(c.getDateCreation()).isNotNull();
    }

    @Test
    void findByType_filtreCorrectement() {
        List<Compte> courants = compteRepository.findByType(TypeCompte.COURANT);
        assertThat(courants).hasSize(2).allMatch(c -> c.getType() == TypeCompte.COURANT);
    }

    @Test
    void findById_etDelete() {
        Compte c = compteRepository.findByType(TypeCompte.EPARGNE).get(0);
        Optional<Compte> trouve = compteRepository.findById(c.getId());
        assertThat(trouve).isPresent();

        compteRepository.deleteById(c.getId());
        assertThat(compteRepository.findById(c.getId())).isEmpty();
    }
}
