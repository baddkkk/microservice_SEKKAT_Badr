package com.badr.comptes.dto;

import com.badr.comptes.enums.TypeCompte;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Données reçues pour créer ou modifier un compte (REST et GraphQL).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteRequestDTO {

    @NotNull(message = "Le solde est obligatoire")
    @PositiveOrZero(message = "Le solde ne peut pas être négatif")
    @Schema(example = "5000.0")
    private Double solde;

    @NotNull(message = "Le type de compte est obligatoire")
    @Schema(example = "COURANT")
    private TypeCompte type;
}
