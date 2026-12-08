package com.badr.comptes.entities;

import com.badr.comptes.enums.TypeCompte;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

/**
 * Entité JPA représentant un compte bancaire.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double solde;

    @Column(updatable = false)
    private LocalDate dateCreation;

    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    @PrePersist
    void avantCreation() {
        if (dateCreation == null) {
            dateCreation = LocalDate.now();
        }
    }
}
