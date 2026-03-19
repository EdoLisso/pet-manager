package com.petmanager.service;

import com.petmanager.dto.PetRequestDto;
import com.petmanager.dto.PetResponseDto;
import com.petmanager.exception.PetNotFoundException;
import com.petmanager.mapper.PetMapper;
import com.petmanager.model.Pet;
import com.petmanager.repository.PetRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@DisplayName("PetServiceImpl Test Class")
class PetServiceImplTest {

    @Mock PetRepository petRepository;
    @Mock PetMapper petMapper;

    @InjectMocks PetServiceImpl petService;

    private Pet samplePet;
    private PetRequestDto sampleRequest;

    @BeforeEach
    void setUp() {
        samplePet = new Pet(1L, "Buddy", "Dog", 3, "Alice");
        sampleRequest = new PetRequestDto("Buddy", "Dog", 3, "Alice");
    }

    @Test
    @DisplayName("Test if findAll() returns all pets as DTOs")
    void findAll_returnsMappedDtos() {
        given(petRepository.findAll()).willReturn(List.of(samplePet));
        given(petMapper.toDto(samplePet)).willReturn(
                new PetResponseDto(1L, "Buddy", "Dog", 3, "Alice"));

        var result = petService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).name()).isEqualTo("Buddy");
    }

    @Test
    @DisplayName("Test if findById() returns DTO when pet exists")
    void findById_existing_returnsDto() {
        given(petRepository.findById(1L)).willReturn(Optional.of(samplePet));
        given(petMapper.toDto(samplePet)).willReturn(
                new PetResponseDto(1L, "Buddy", "Dog", 3, "Alice"));

        var result = petService.findById(1L);

        assertThat(result.id()).isEqualTo(1L);
    }

    @Test
    @DisplayName("Test if findById() throws PetNotFoundException when pet does not exist")
    void findById_notFound_throwsException() {
        given(petRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> petService.findById(99L))
                .isInstanceOf(PetNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Test if create() persists and returns the new pet")
    void create_persistsAndReturnsPet() {
        given(petMapper.toEntity(sampleRequest)).willReturn(samplePet);
        given(petRepository.save(samplePet)).willReturn(samplePet);
        given(petMapper.toDto(samplePet)).willReturn(
                new PetResponseDto(1L, "Buddy", "Dog", 3, "Alice"));

        var result = petService.create(sampleRequest);

        assertThat(result.name()).isEqualTo("Buddy");
        verify(petRepository).save(samplePet);
    }

    @Test
    @DisplayName("Test if update() modifies and returns the pet")
    void update_existing_returnsUpdatedDto() {
        given(petRepository.findById(1L)).willReturn(Optional.of(samplePet));
        given(petRepository.save(samplePet)).willReturn(samplePet);
        given(petMapper.toDto(samplePet)).willReturn(
                new PetResponseDto(1L, "Buddy", "Dog", 3, "Alice"));

        var result = petService.update(1L, sampleRequest);

        assertThat(result).isNotNull();
        verify(petMapper).updateEntity(samplePet, sampleRequest);
    }

    @Test
    @DisplayName("Test if update() throws PetNotFoundException when pet does not exist")
    void update_notFound_throwsException() {
        given(petRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> petService.update(99L, sampleRequest))
                .isInstanceOf(PetNotFoundException.class);
    }

    @Test
    @DisplayName("Test if delete() removes the pet when it exists")
    void delete_existing_callsRepository() {
        given(petRepository.existsById(1L)).willReturn(true);

        petService.delete(1L);

        verify(petRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Test if delete() throws PetNotFoundException when pet does not exist")
    void delete_notFound_throwsException() {
        given(petRepository.existsById(99L)).willReturn(false);

        assertThatThrownBy(() -> petService.delete(99L))
                .isInstanceOf(PetNotFoundException.class);
    }
}