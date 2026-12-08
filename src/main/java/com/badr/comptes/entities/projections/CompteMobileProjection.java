package com.badr.comptes.entities.projections;

import com.badr.comptes.entities.Compte;
import com.badr.comptes.enums.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection « mobile » : id, solde et type.
 * Utilisation : GET /data/comptes?projection=mobile
 */
@Projection(name = "mobile", types = Compte.class)
public interface CompteMobileProjection {
    Long getId();

    Double getSolde();

    TypeCompte getType();
}
