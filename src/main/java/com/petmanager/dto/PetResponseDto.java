package com.petmanager.dto;

public record PetResponseDto(
        Long id,
        String name,
        String species,
        Integer age,
        String ownerName
) {}