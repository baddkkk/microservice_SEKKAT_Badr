package com.badr.comptes.services;

import com.badr.comptes.dto.CompteRequestDTO;
import com.badr.comptes.dto.CompteResponseDTO;
import com.badr.comptes.enums.TypeCompte;

import java.util.List;

/**
 * Couche métier du micro-service.
 */
public interface CompteService {

    CompteResponseDTO addCompte(CompteRequestDTO request);

    List<CompteResponseDTO> getAllComptes();

    List<CompteResponseDTO> getComptesByType(TypeCompte type);

    CompteResponseDTO getCompteById(Long id);

    CompteResponseDTO updateCompte(Long id, CompteRequestDTO request);

    void deleteCompte(Long id);
}
