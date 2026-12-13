package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

import java.util.UUID;

public interface PantryIngredientRepository extends JpaRepository<PantryIngredient, Long> {
    void deleteAllByUuid(UUID uuid);

    PantryIngredient findAllByUuid(UUID uuid);
}
