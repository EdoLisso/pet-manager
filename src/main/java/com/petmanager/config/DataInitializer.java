package com.petmanager.config;

import com.petmanager.constants.PetConstants;
import com.petmanager.dto.PetRequestDto;
import com.petmanager.service.PetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile(PetConstants.DBProfiles.RELATIONAL)
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner initSamplePetData(PetService petService) {
        return args -> {
            petService.create(new PetRequestDto("Fido", "Dog", 3, "Mario Rossi"));
            petService.create(new PetRequestDto("Micio", "Cat", 5, "Paolo Verdi"));
            petService.create(new PetRequestDto("Bugs", "Rabbit", 1, null));
        };
    }
}