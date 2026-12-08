package com.badr.comptes.repositories;

import com.badr.comptes.entities.Compte;
import com.badr.comptes.enums.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

/**
 * DAO Spring Data. Annoté avec @RepositoryRestResource pour être exposé
 * automatiquement par Spring Data REST (sous /data/comptes).
 */
@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes")
public interface CompteRepository extends JpaRepository<Compte, Long> {

    // GET /data/comptes/search/byType?t=COURANT
    @RestResource(path = "byType", rel = "byType")
    List<Compte> findByType(@Param("t") TypeCompte type);
}
