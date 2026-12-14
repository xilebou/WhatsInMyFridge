package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;

import java.util.UUID;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    Recipe findFirstByUuid(UUID uuid);
    void deleteByUuid(UUID uuid);
}
