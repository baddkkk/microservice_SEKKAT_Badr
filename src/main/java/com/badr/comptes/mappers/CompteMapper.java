package com.badr.comptes.mappers;

import com.badr.comptes.dto.CompteRequestDTO;
import com.badr.comptes.dto.CompteResponseDTO;
import com.badr.comptes.entities.Compte;
import org.springframework.stereotype.Component;

/**
 * Conversion Entité <-> DTO.
 */
@Component
public class CompteMapper {

    public Compte toEntity(CompteRequestDTO dto) {
        return Compte.builder()
                .solde(dto.getSolde())
                .type(dto.getType())
                .build();
    }

    public CompteResponseDTO toDto(Compte compte) {
        return CompteResponseDTO.builder()
                .id(compte.getId())
                .solde(compte.getSolde())
                .dateCreation(compte.getDateCreation())
                .type(compte.getType())
                .build();
    }

    public void updateEntity(CompteRequestDTO dto, Compte compte) {
        compte.setSolde(dto.getSolde());
        compte.setType(dto.getType());
    }
}
