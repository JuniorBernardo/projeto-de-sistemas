package com.xpto.petadopt.controllers;

import com.xpto.petadopt.dto.PetDTO;
import com.xpto.petadopt.services.PetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pets")
@RequiredArgsConstructor
@Tag(name = "Administrador", description = "Visao do administrador: cadastrar e listar todos os pets")
public class PetController {

    private final PetService service;

    @GetMapping
    @Operation(summary = "Listar todos os pets",
               description = "Retorna todos os pets cadastrados, em qualquer status.")
    public ResponseEntity<List<PetDTO>> listar() {
        return ResponseEntity.ok(service.listarPets());
    }

    @PostMapping
    @Operation(summary = "Cadastrar pet",
               description = "Cadastra um novo pet. Ele entra com o status DISPONIVEL.")
    public ResponseEntity<PetDTO> salvar(@RequestBody PetDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrarPet(dto));
    }
}
