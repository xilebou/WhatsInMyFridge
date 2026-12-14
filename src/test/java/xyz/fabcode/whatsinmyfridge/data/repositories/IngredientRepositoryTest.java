package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class IngredientRepositoryTest {

    @Autowired
    private IngredientRepository ingredientRepository;

    @Test
    void testSaveAndFind() {
        Ingredient ingredient = new Ingredient();
        ingredient.setName("Flour");
        ingredient.setDescription("All purpose flour");
        ingredient.setUnit(Ingredient.QuantityUnit.G);

        Ingredient saved = ingredientRepository.save(ingredient);
        assertNotNull(saved.getId());

        Ingredient found = ingredientRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Flour", found.getName());
    }
}
