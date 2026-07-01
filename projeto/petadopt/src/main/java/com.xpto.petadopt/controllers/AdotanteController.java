package com.xpto.petadopt.controllers;

import com.xpto.petadopt.dto.AdocaoDTO;
import com.xpto.petadopt.dto.PetDTO;
import com.xpto.petadopt.services.PetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/adotante/pets")
@RequiredArgsConstructor
@Tag(name = "Adotante",
     description = "Visao do adotante: listar disponiveis, ver detalhes e solicitar adocao")
public class AdotanteController {

    private final PetService service;

    @GetMapping
    @Operation(summary = "Listar pets disponiveis",
               description = "Lista apenas os pets com status DISPONIVEL.")
    public ResponseEntity<List<PetDTO>> listarDisponiveis() {
        return ResponseEntity.ok(service.listarDisponiveis());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Visualizar detalhes do pet",
               description = "Retorna os dados de um pet pelo seu id.")
    public ResponseEntity<PetDTO> visualizar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping("/{id}/adocao")
    @Operation(summary = "Solicitar adocao",
               description = "Solicita a adocao de um pet disponivel. O status passa para EM_ADOCAO.")
    public ResponseEntity<PetDTO> solicitarAdocao(@PathVariable Long id,
                                                  @RequestBody(required = false) AdocaoDTO dto) {
        return ResponseEntity.ok(service.solicitarAdocao(id, dto));
    }
}
