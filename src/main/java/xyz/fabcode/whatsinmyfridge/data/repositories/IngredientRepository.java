package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Ingredient findFirstByName(String name);
}
