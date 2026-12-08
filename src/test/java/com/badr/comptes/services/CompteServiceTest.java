package com.badr.comptes.services;

import com.badr.comptes.dto.CompteRequestDTO;
import com.badr.comptes.dto.CompteResponseDTO;
import com.badr.comptes.entities.Compte;
import com.badr.comptes.enums.TypeCompte;
import com.badr.comptes.exceptions.CompteNotFoundException;
import com.badr.comptes.mappers.CompteMapper;
import com.badr.comptes.repositories.CompteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CompteServiceTest {

    @Mock
    private CompteRepository compteRepository;

    @Spy
    private CompteMapper compteMapper = new CompteMapper();

    @InjectMocks
    private CompteServiceImpl compteService;

    @Test
    void addCompte_retourneLeDtoAvecId() {
        when(compteRepository.save(any(Compte.class))).thenAnswer(inv -> {
            Compte c = inv.getArgument(0);
            c.setId(1L);
            return c;
        });

        CompteResponseDTO dto = compteService.addCompte(new CompteRequestDTO(500.0, TypeCompte.COURANT));

        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getSolde()).isEqualTo(500.0);
        assertThat(dto.getType()).isEqualTo(TypeCompte.COURANT);
    }

    @Test
    void addCompte_soldeNegatif_leveUneException() {
        assertThatThrownBy(() -> compteService.addCompte(new CompteRequestDTO(-1.0, TypeCompte.COURANT)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void getCompteById_inexistant_leveCompteNotFound() {
        when(compteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> compteService.getCompteById(99L))
                .isInstanceOf(CompteNotFoundException.class);
    }
}
