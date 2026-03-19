package com.petmanager.exception;

import com.petmanager.constants.PetConstants;

public class PetNotFoundException extends RuntimeException {

    public PetNotFoundException(Long petId) {
        super(PetConstants.ErrorMessages.PET_NOT_FOUND.formatted(petId));
    }

}