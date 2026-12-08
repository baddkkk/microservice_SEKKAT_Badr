package com.badr.comptes.web;

import com.badr.comptes.dto.CompteRequestDTO;
import com.badr.comptes.dto.CompteResponseDTO;
import com.badr.comptes.enums.TypeCompte;
import com.badr.comptes.services.CompteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
@Tag(name = "Comptes", description = "Gestion des comptes bancaires")
public class CompteRestController {

    private final CompteService compteService;

    @Operation(summary = "Liste des comptes (filtrable par type)")
    @GetMapping
    public List<CompteResponseDTO> comptes(@RequestParam(required = false) TypeCompte type) {
        return type == null ? compteService.getAllComptes() : compteService.getComptesByType(type);
    }

    @Operation(summary = "Consulter un compte par son identifiant")
    @GetMapping("/{id}")
    public CompteResponseDTO compte(@PathVariable Long id) {
        return compteService.getCompteById(id);
    }

    @Operation(summary = "Créer un compte")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompteResponseDTO save(@Valid @RequestBody CompteRequestDTO request) {
        return compteService.addCompte(request);
    }

    @Operation(summary = "Modifier un compte")
    @PutMapping("/{id}")
    public CompteResponseDTO update(@PathVariable Long id, @Valid @RequestBody CompteRequestDTO request) {
        return compteService.updateCompte(id, request);
    }

    @Operation(summary = "Supprimer un compte")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        compteService.deleteCompte(id);
    }
}
