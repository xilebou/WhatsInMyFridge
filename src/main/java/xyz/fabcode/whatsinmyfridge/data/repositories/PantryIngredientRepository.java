package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

public interface PantryIngredientRepository extends JpaRepository<PantryIngredient, Long> {
}
