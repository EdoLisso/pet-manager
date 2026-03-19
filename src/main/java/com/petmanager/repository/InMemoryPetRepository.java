package com.petmanager.repository;

import com.petmanager.constants.PetConstants;
import com.petmanager.model.Pet;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * When the migration to a non-relational DB takes place, this class 
 * will be replaced by a new implementation of PetRepository, annotated 
 * with @Profile(PetConstants.DBProfiles.NON_RELATIONAL), without any 
 * impact on the service or controller layers.
 */

@Repository
@Profile(PetConstants.DBProfiles.RELATIONAL)
public class InMemoryPetRepository implements PetRepository {

    private final Map<Long, Pet> petTable = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    @Override
    public Pet save(Pet pet) {
        if (pet.getId() == null) {
            pet.setId(idSequence.getAndIncrement());
        }

        petTable.put(pet.getId(), pet);

        return pet;
    }

    @Override
    public Optional<Pet> findById(Long petId) {
        return Optional.ofNullable(petTable.get(petId));
    }

    @Override
    public List<Pet> findAll() {
        return new ArrayList<>(petTable.values());
    }

    @Override
    public void deleteById(Long petId) {
        petTable.remove(petId);
    }

    @Override
    public boolean existsById(Long petId) {
        return petTable.containsKey(petId);
    }
}