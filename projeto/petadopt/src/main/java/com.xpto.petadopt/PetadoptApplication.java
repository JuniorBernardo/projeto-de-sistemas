package com.xpto.petadopt;

import com.xpto.petadopt.dto.PetDTO;
import com.xpto.petadopt.services.PetService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PetadoptApplication {

    public static void main(String[] args) {
        SpringApplication.run(PetadoptApplication.class, args);
    }

    @Bean
    CommandLineRunner init(PetService petService) {
        return args -> {
            cadastrar(petService, "Rex", "Cachorro", "Vira-lata", 3);
            cadastrar(petService, "Thor", "Cachorro", "Pastor-alemao", 2);
            cadastrar(petService, "Mia", "Gato", "Siames", 1);
            System.out.println("====== PETS DE TESTE CADASTRADOS NO H2 ======");
        };
    }

    private void cadastrar(PetService service, String nome, String especie, String raca, int idade) {
        PetDTO dto = new PetDTO();
        dto.setNome(nome);
        dto.setEspecie(especie);
        dto.setRaca(raca);
        dto.setIdade(idade);
        service.cadastrarPet(dto);
    }
}
