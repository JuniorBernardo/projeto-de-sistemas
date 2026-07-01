package com.xpto.petadopt.services;

import com.xpto.petadopt.dto.AdocaoDTO;
import com.xpto.petadopt.dto.PetDTO;
import com.xpto.petadopt.entities.Pet;
import com.xpto.petadopt.entities.StatusPet;
import com.xpto.petadopt.exceptions.RecursoNaoEncontradoException;
import com.xpto.petadopt.repositories.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository repository;

    // ===== Visao do Administrador =====

    public List<PetDTO> listarPets() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public PetDTO cadastrarPet(PetDTO dto) {
        Pet pet = toEntity(dto);
        pet.setId(null);
        pet.setStatus(StatusPet.DISPONIVEL);
        pet.setNomeAdotante(null);
        return toDTO(repository.save(pet));
    }

    // ===== Visao do Adotante =====

    public List<PetDTO> listarDisponiveis() {
        return repository.findByStatus(StatusPet.DISPONIVEL).stream().map(this::toDTO).toList();
    }

    public PetDTO buscarPorId(Long id) {
        Pet pet = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pet nao encontrado: id " + id));
        return toDTO(pet);
    }

    public PetDTO solicitarAdocao(Long id, AdocaoDTO dto) {
        Pet pet = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pet nao encontrado: id " + id));

        if (pet.getStatus() != StatusPet.DISPONIVEL) {
            throw new IllegalStateException(
                    "Pet nao esta disponivel para adocao (status atual: " + pet.getStatus() + ")");
        }

        pet.setStatus(StatusPet.EM_ADOCAO);
        pet.setNomeAdotante(dto != null ? dto.getNomeAdotante() : null);
        return toDTO(repository.save(pet));
    }

    // ===== Mapeamento Entity <-> DTO =====

    private PetDTO toDTO(Pet pet) {
        PetDTO dto = new PetDTO();
        dto.setId(pet.getId());
        dto.setNome(pet.getNome());
        dto.setEspecie(pet.getEspecie());
        dto.setRaca(pet.getRaca());
        dto.setIdade(pet.getIdade());
        dto.setStatus(pet.getStatus() != null ? pet.getStatus().name() : null);
        return dto;
    }

    private Pet toEntity(PetDTO dto) {
        Pet pet = new Pet();
        pet.setNome(dto.getNome());
        pet.setEspecie(dto.getEspecie());
        pet.setRaca(dto.getRaca());
        pet.setIdade(dto.getIdade());
        return pet;
    }
}
