package com.badr.comptes.entities.projections;

import com.badr.comptes.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection « resume » : seulement le solde.
 * Utilisation : GET /data/comptes?projection=resume
 */
@Projection(name = "resume", types = Compte.class)
public interface CompteResumeProjection {
    Double getSolde();
}
