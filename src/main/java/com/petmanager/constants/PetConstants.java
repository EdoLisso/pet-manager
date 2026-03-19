package com.petmanager.constants;

public final class PetConstants {
    private PetConstants() {}

    public static final class ApiPaths {
        private ApiPaths() {}
        public static final String BASE_PATH = "/api/pets";
    }

    public static final class Validation {
        private Validation() {}

        public static final String NAME_REQUIRED = "Name is required";
        public static final String SPECIES_REQUIRED = "Species is required";
        public static final String AGE_REQUIRED = "Age is required";
        public static final String INVALID_AGE = "Age must be greater than or equal to 0";
    }

    public static final class ErrorMessages {
        private ErrorMessages() {}

        public static final String PET_NOT_FOUND = "Pet with id %d was not found.";
        public static final String UNEXPECTED_ERROR = "An unexpected error occurred.";
        public static final String VALIDATION_FAILED = "Validation Failed";
        public static final String NOT_FOUND = "Not Found";
    }

    public static final class DBProfiles {
        private DBProfiles() {}

        public static final String RELATIONAL = "relational";

        //public static final String NON_RELATIONAL = "non-relational";
    }

    public static final class Constraints {
        private Constraints() {}

        public static final int MIN_PET_AGE = 0;
    }
}