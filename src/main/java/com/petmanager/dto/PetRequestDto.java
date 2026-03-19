package com.petmanager.dto;

import com.petmanager.constants.PetConstants;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PetRequestDto(
        @NotBlank(message = PetConstants.Validation.NAME_REQUIRED)
        String name,

        @NotBlank(message = PetConstants.Validation.SPECIES_REQUIRED)
        String species,

        @Min(value = PetConstants.Constraints.MIN_PET_AGE, message = PetConstants.Validation.INVALID_MIN_AGE)
        Integer age,
        
        String ownerName
) {}