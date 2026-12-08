package com.badr.comptes.web;

import com.badr.comptes.dto.CompteRequestDTO;
import com.badr.comptes.enums.TypeCompte;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Test de bout en bout : API REST (/api) et Spring Data REST (/data).
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CompteRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private long creer(double solde, TypeCompte type) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/comptes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CompteRequestDTO(solde, type))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andReturn();
        JsonNode json = objectMapper.readTree(result.getResponse().getContentAsString());
        return json.get("id").asLong();
    }

    @Test
    void crud_complet() throws Exception {
        long id = creer(1500.0, TypeCompte.COURANT);

        mockMvc.perform(get("/api/comptes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.solde").value(1500.0))
                .andExpect(jsonPath("$.type").value("COURANT"));

        mockMvc.perform(put("/api/comptes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CompteRequestDTO(2500.0, TypeCompte.EPARGNE))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.solde").value(2500.0))
                .andExpect(jsonPath("$.type").value("EPARGNE"));

        mockMvc.perform(delete("/api/comptes/{id}", id)).andExpect(status().isNoContent());
        mockMvc.perform(get("/api/comptes/{id}", id)).andExpect(status().isNotFound());
    }

    @Test
    void creation_soldeNegatif_renvoie400() throws Exception {
        mockMvc.perform(post("/api/comptes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"solde\": -10, \"type\": \"COURANT\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void liste_filtreeParType() throws Exception {
        creer(10.0, TypeCompte.EPARGNE);
        mockMvc.perform(get("/api/comptes").param("type", "EPARGNE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type").value("EPARGNE"));
    }

    @Test
    void springDataRest_etProjections() throws Exception {
        creer(777.0, TypeCompte.COURANT);

        mockMvc.perform(get("/data/comptes")).andExpect(status().isOk());
        mockMvc.perform(get("/data/comptes").param("projection", "mobile")).andExpect(status().isOk());
        mockMvc.perform(get("/data/comptes/search/byType").param("t", "COURANT")).andExpect(status().isOk());
    }
}
