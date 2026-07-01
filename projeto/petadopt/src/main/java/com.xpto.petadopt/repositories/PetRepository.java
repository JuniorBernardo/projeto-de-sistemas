package com.xpto.petadopt.repositories;

import com.xpto.petadopt.entities.Pet;
import com.xpto.petadopt.entities.StatusPet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByStatus(StatusPet status);
}
