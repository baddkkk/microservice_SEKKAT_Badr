package com.badr.comptes.services;

import com.badr.comptes.dto.CompteRequestDTO;
import com.badr.comptes.dto.CompteResponseDTO;
import com.badr.comptes.entities.Compte;
import com.badr.comptes.enums.TypeCompte;
import com.badr.comptes.exceptions.CompteNotFoundException;
import com.badr.comptes.mappers.CompteMapper;
import com.badr.comptes.repositories.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    @Override
    public CompteResponseDTO addCompte(CompteRequestDTO request) {
        verifierSolde(request);
        Compte compte = compteRepository.save(compteMapper.toEntity(request));
        return compteMapper.toDto(compte);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> getAllComptes() {
        return compteRepository.findAll().stream().map(compteMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> getComptesByType(TypeCompte type) {
        return compteRepository.findByType(type).stream().map(compteMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompteResponseDTO getCompteById(Long id) {
        return compteMapper.toDto(chercher(id));
    }

    @Override
    public CompteResponseDTO updateCompte(Long id, CompteRequestDTO request) {
        verifierSolde(request);
        Compte compte = chercher(id);
        compteMapper.updateEntity(request, compte);
        return compteMapper.toDto(compteRepository.save(compte));
    }

    @Override
    public void deleteCompte(Long id) {
        compteRepository.delete(chercher(id));
    }

    private Compte chercher(Long id) {
        return compteRepository.findById(id).orElseThrow(() -> new CompteNotFoundException(id));
    }

    // Règle métier (vérifiée aussi pour GraphQL, qui ne passe pas par @Valid)
    private void verifierSolde(CompteRequestDTO request) {
        if (request.getSolde() == null || request.getSolde() < 0) {
            throw new IllegalArgumentException("Le solde ne peut pas être négatif");
        }
        if (request.getType() == null) {
            throw new IllegalArgumentException("Le type de compte est obligatoire");
        }
    }
}
