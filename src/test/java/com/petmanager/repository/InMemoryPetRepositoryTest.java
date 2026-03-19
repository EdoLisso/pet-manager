package com.petmanager.repository;

import com.petmanager.model.Pet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("InMemoryPetRepository Test Class")
class InMemoryPetRepositoryTest {

    private InMemoryPetRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryPetRepository();
    }

    @Test
    @DisplayName("Test if save() assigns an auto-generated id to a new pet")
    void save_newPet_assignsId() {
        var pet = new Pet(null, "Buddy", "Dog", 3, "Alice");
        var saved = repository.save(pet);

        assertThat(saved.getId()).isNotNull().isPositive();
    }

    @Test
    @DisplayName("Test if save() preserves an existing id on update")
    void save_existingPet_keepsId() {
        var pet = new Pet(null, "Buddy", "Dog", 3, "Alice");
        var saved = repository.save(pet);

        saved.setName("Buddy Updated");
        var updated = repository.save(saved);

        assertThat(updated.getId()).isEqualTo(saved.getId());
        assertThat(updated.getName()).isEqualTo("Buddy Updated");
    }

    @Test
    @DisplayName("Test if findById() returns the pet when it exists")
    void findById_existing_returnsPet() {
        var saved = repository.save(new Pet(null, "Whiskers", "Cat", 5, null));
        var result = repository.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Whiskers");
    }

    @Test
    @DisplayName("Test if findById() returns empty when pet does not exist")
    void findById_notExisting_returnsEmpty() {
        assertThat(repository.findById(999L)).isEmpty();
    }

    @Test
    @DisplayName("Test if findAll() returns all saved pets")
    void findAll_returnsSavedPets() {
        repository.save(new Pet(null, "Buddy",    "Dog", 3, "Alice"));
        repository.save(new Pet(null, "Whiskers", "Cat", 5, null));

        assertThat(repository.findAll()).hasSize(2);
    }

    @Test
    @DisplayName("Test if deleteById() removes the pet")
    void deleteById_removesPet() {
        var saved = repository.save(new Pet(null, "Thumper", "Rabbit", 1, null));

        repository.deleteById(saved.getId());

        assertThat(repository.existsById(saved.getId())).isFalse();
    }

    @Test
    @DisplayName("Test if existsById() returns true for a saved pet")
    void existsById_savedPet_returnsTrue() {
        var saved = repository.save(new Pet(null, "Buddy", "Dog", 3, "Alice"));
        assertThat(repository.existsById(saved.getId())).isTrue();
    }
}