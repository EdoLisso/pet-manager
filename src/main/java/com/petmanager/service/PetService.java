package com.petmanager.service;

import com.petmanager.dto.PetRequestDto;
import com.petmanager.dto.PetResponseDto;

import java.util.List;

public interface PetService {

    List<PetResponseDto> findAll();

    PetResponseDto findById(Long petId);

    PetResponseDto create(PetRequestDto petRequestDto);

    PetResponseDto update(Long petId, PetRequestDto petRequestDto);

    void delete(Long petId);
}