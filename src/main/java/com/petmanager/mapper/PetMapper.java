package com.petmanager.mapper;

import com.petmanager.constants.PetConstants;
import com.petmanager.dto.PetRequestDto;
import com.petmanager.dto.PetResponseDto;
import com.petmanager.model.Pet;
import org.springframework.stereotype.Component;

@Component
public class PetMapper {

    public Pet toEntity(PetRequestDto petRequestDto) {
        var pet = new Pet();

        pet.setName(petRequestDto.name());
        pet.setSpecies(petRequestDto.species());
        pet.setAge(petRequestDto.age());
        pet.setOwnerName(petRequestDto.ownerName());
        
        return pet;
    }

    public void updateEntity(Pet pet, PetRequestDto petRequestDto) {
        pet.setName(petRequestDto.name());
        pet.setSpecies(petRequestDto.species());
        pet.setAge(petRequestDto.age());
        pet.setOwnerName(petRequestDto.ownerName());
    }

    public PetResponseDto toDto(Pet pet) {
        return new PetResponseDto(
                pet.getId(),
                pet.getName(),
                pet.getSpecies(),
                pet.getAge(),
                pet.getOwnerName()
        );
    }
}