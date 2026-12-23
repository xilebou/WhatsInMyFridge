package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import xyz.fabcode.whatsinmyfridge.data.entities.Cook;
import xyz.fabcode.whatsinmyfridge.data.entities.CookIngredient;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class CookRepositoryTest {

    @Autowired
    private CookRepository cookRepository;

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private PantryIngredientRepository pantryIngredientRepository;

    @Test
    void testSaveAndFind() {
        Recipe recipe = new Recipe();
        recipe.setUuid(UUID.randomUUID());
        recipe.setName("Pancakes");
        recipeRepository.save(recipe);

        PantryIngredient ingredient = new PantryIngredient();
        ingredient.setUuid(UUID.randomUUID());
        ingredient.setName("Flour");
        pantryIngredientRepository.save(ingredient);

        Cook cook = new Cook();
        cook.setUuid(UUID.randomUUID());
        cook.setTime(LocalDateTime.now());
        cook.setRecipe(recipe);

        CookIngredient cookIngredient = new CookIngredient();
        cookIngredient.setCook(cook);
        cookIngredient.setIngredient(ingredient);
        cookIngredient.setQuantityUsed(10.0);
        cook.setIngredients(List.of(cookIngredient));

        Cook saved = cookRepository.save(cook);
        assertNotNull(saved.getId());

        Cook found = cookRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals(saved.getUuid(), found.getUuid());
        assertEquals(recipe.getId(), found.getRecipe().getId());
        assertFalse(found.getIngredients().isEmpty());
    }

    @Test
    void testDelete() {
        Cook cook = new Cook();
        cook.setUuid(UUID.randomUUID());
        cook.setTime(LocalDateTime.now());
        
        Cook saved = cookRepository.save(cook);
        cookRepository.delete(saved);
        
        Cook found = cookRepository.findById(saved.getId()).orElse(null);
        assertNull(found);
    }
}
