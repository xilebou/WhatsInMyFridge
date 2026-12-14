package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;

import java.util.UUID;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Ingredient findFirstByName(String name);

    int countByUuid(UUID uuid);

    double countAllByNameOrUuid(String name, UUID uuid);

    Ingredient findFirstByUuid(UUID genericUuid);

    int countAllByName(String name);

    int countAllByUuid(UUID uuid);
}
