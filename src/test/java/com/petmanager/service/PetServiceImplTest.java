package com.petmanager.service;

import com.petmanager.dto.PetRequestDto;
import com.petmanager.dto.PetResponseDto;
import com.petmanager.exception.PetNotFoundException;
import com.petmanager.mapper.PetMapper;
import com.petmanager.model.Pet;
import com.petmanager.repository.PetRepository;
import com.petmanager.repository.PetRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("PetServiceImpl Test Class")
class PetServiceImplTest {

    private PetRepository petRepository;
    private PetServiceImpl petServiceImpl;
    private PetRequestDto petRequestDto;

    @BeforeEach
    void setUp() {
        petRequestDto = new PetRequestDto("Fido", "Dog", 3, "Alice");
        petRepository = new PetRepositoryImpl();
        petServiceImpl = new PetServiceImpl(petRepository, new PetMapper());
    }

    @Test
    @DisplayName("Test if findAll() returns all pets as DTOs")
    void findAll_returnsMappedDtos() {
        petRepository.save(new Pet(null, "Fido", "Dog", 3, "Alice"));
        petRepository.save(new Pet(null, "Micio", "Cat", 5, "Bob"));

        var result = petServiceImpl.findAll();

        assertThat(result).hasSize(2);
        assertThat(result.stream().map(PetResponseDto::name).toList()).contains("Fido", "Micio");
    }

    @Test
    @DisplayName("Test if findById() returns DTO when pet exists")
    void findById_existing_returnsDto() {
        var saved = petRepository.save(new Pet(null, "Fido", "Dog", 3, "Alice"));

        var result = petServiceImpl.findById(saved.getId());

        assertThat(result.id()).isEqualTo(saved.getId());
        assertThat(result.name()).isEqualTo("Fido");
    }

    @Test
    @DisplayName("Test if findById() throws PetNotFoundException when pet does not exist")
    void findById_notFound_throwsException() {
        assertThatThrownBy(() -> petServiceImpl.findById(99L))
                .isInstanceOf(PetNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Test if create() persists and returns the new pet")
    void create_persistsAndReturnsPet() {
        var result = petServiceImpl.create(petRequestDto);

        assertThat(result.name()).isEqualTo("Fido");
        assertThat(petRepository.findById(result.id())).isPresent();
    }

    @Test
    @DisplayName("Test if update() modifies and returns the pet")
    void update_existing_returnsUpdatedDto() {
        var existing = petRepository.save(new Pet(null, "Old", "Dog", 1, "Alice"));
        var updateRequest = new PetRequestDto("New", "Cat", 4, "Charlie");

        var result = petServiceImpl.update(existing.getId(), updateRequest);

        assertThat(result.name()).isEqualTo("New");
        assertThat(result.species()).isEqualTo("Cat");
        assertThat(result.age()).isEqualTo(4);
    }

    @Test
    @DisplayName("Test if update() throws PetNotFoundException when pet does not exist")
    void update_notFound_throwsException() {
        assertThatThrownBy(() -> petServiceImpl.update(99L, petRequestDto))
                .isInstanceOf(PetNotFoundException.class);
    }

    @Test
    @DisplayName("Test if delete() removes the pet when it exists")
    void delete_existing_callsRepository() {
        var existing = petRepository.save(new Pet(null, "Fido", "Dog", 3, "Alice"));

        petServiceImpl.delete(existing.getId());

        assertThat(petRepository.existsById(existing.getId())).isFalse();
    }

    @Test
    @DisplayName("Test if delete() throws PetNotFoundException when pet does not exist")
    void delete_notFound_throwsException() {
        assertThatThrownBy(() -> petServiceImpl.delete(99L)).isInstanceOf(PetNotFoundException.class);
    }
}