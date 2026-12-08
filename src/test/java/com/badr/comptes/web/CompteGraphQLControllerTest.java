package com.badr.comptes.web;

import com.badr.comptes.dto.CompteResponseDTO;
import com.badr.comptes.enums.TypeCompte;
import com.badr.comptes.exceptions.CompteNotFoundException;
import com.badr.comptes.services.CompteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.graphql.test.tester.GraphQlTester;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@GraphQlTest(CompteGraphQLController.class)
class CompteGraphQLControllerTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @MockBean
    private CompteService compteService;

    @Test
    void comptes_retourneLaListe() {
        when(compteService.getAllComptes()).thenReturn(List.of(
                new CompteResponseDTO(1L, 1000.0, LocalDate.of(2025, 1, 1), TypeCompte.COURANT)));

        graphQlTester.document("{ comptes { id solde type } }")
                .execute()
                .path("comptes[0].solde").entity(Double.class).isEqualTo(1000.0)
                .path("comptes[0].type").entity(String.class).isEqualTo("COURANT");
    }

    @Test
    void saveCompte_creeUnCompte() {
        when(compteService.addCompte(any())).thenReturn(
                new CompteResponseDTO(2L, 800.0, LocalDate.of(2025, 1, 1), TypeCompte.EPARGNE));

        graphQlTester.document("mutation { saveCompte(compte: {solde: 800, type: EPARGNE}) { id solde type } }")
                .execute()
                .path("saveCompte.id").entity(String.class).isEqualTo("2")
                .path("saveCompte.type").entity(String.class).isEqualTo("EPARGNE");
    }

    @Test
    void compteById_inexistant_renvoieUneErreurNotFound() {
        when(compteService.getCompteById(99L)).thenThrow(new CompteNotFoundException(99L));

        graphQlTester.document("{ compteById(id: 99) { id } }")
                .execute()
                .errors()
                .expect(e -> e.getMessage() != null && e.getMessage().contains("99"));
    }
}
