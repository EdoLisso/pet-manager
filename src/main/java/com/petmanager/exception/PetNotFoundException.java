package com.petmanager.exception;

import com.petmanager.constants.PetConstants;

public class PetNotFoundException extends RuntimeException {

    private final Long petId;

    public PetNotFoundException(Long petId) {
        super(PetConstants.ErrorMessages.PET_NOT_FOUND.formatted(petId));
        this.petId = petId;
    }

    public Long getPetId() {
        return petId;
    }
}