package com.badr.comptes.dto;

import com.badr.comptes.enums.TypeCompte;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Données renvoyées au client.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteResponseDTO {
    private Long id;
    private Double solde;
    private LocalDate dateCreation;
    private TypeCompte type;
}
