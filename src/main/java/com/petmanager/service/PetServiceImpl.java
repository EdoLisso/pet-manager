package com.petmanager.service;

import com.petmanager.dto.PetRequestDto;
import com.petmanager.dto.PetResponseDto;
import com.petmanager.exception.PetNotFoundException;
import com.petmanager.mapper.PetMapper;
import com.petmanager.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final PetMapper petMapper;

    public PetServiceImpl(PetRepository petRepository, PetMapper petMapper) {
        this.petRepository = petRepository;
        this.petMapper = petMapper;
    }

    @Override
    public List<PetResponseDto> findAll() {
        return petRepository.findAll()
                .stream()
                .map(petMapper::toDto)
                .toList();
    }

    @Override
    public PetResponseDto findById(Long petId) {
        return petRepository.findById(petId)
                .map(petMapper::toDto)
                .orElseThrow(() -> new PetNotFoundException(petId));
    }

    @Override
    public PetResponseDto create(PetRequestDto petRequestDto) {
        var pet = petMapper.toEntity(petRequestDto);
        var saved = petRepository.save(pet);

        return petMapper.toDto(saved);
    }

    @Override
    public PetResponseDto update(Long petId, PetRequestDto petRequestDto) {
        var pet = petRepository.findById(petId)
                .orElseThrow(() -> new PetNotFoundException(petId));

        petMapper.updateEntity(pet, petRequestDto);
        var updated = petRepository.save(pet);

        return petMapper.toDto(updated);
    }

    @Override
    public void delete(Long petId) {
        if (!petRepository.existsById(petId)) {
            throw new PetNotFoundException(petId);
        }
        
        petRepository.deleteById(petId);
    }
}