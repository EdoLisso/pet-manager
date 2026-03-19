package com.petmanager.controller;

import com.petmanager.constants.PetConstants;
import com.petmanager.dto.PetRequestDto;
import com.petmanager.dto.PetResponseDto;
import com.petmanager.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(PetConstants.ApiPaths.BASE_PATH)
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping
    public ResponseEntity<List<PetResponseDto>> findAllPets() {
        return ResponseEntity.ok(petService.findAll());
    }

    @GetMapping(PetConstants.ApiPaths.ID_PATH_VARIABLE)
    public ResponseEntity<PetResponseDto> findPetById(@PathVariable Long id) {
        return ResponseEntity.ok(petService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PetResponseDto> createPet(@Valid @RequestBody PetRequestDto request) {
        var created = petService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping(PetConstants.ApiPaths.ID_PATH_VARIABLE)
    public ResponseEntity<PetResponseDto> updatePet(
            @PathVariable Long id,
            @Valid @RequestBody PetRequestDto request) {
        return ResponseEntity.ok(petService.update(id, request));
    }

    @DeleteMapping(PetConstants.ApiPaths.ID_PATH_VARIABLE)
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        petService.delete(id);
        return ResponseEntity.noContent().build();
    }
}