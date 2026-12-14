package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class PantryIngredientRepositoryTest {

    @Autowired
    private PantryIngredientRepository pantryIngredientRepository;

    @Test
    void testSaveAndFindByUuid() {
        UUID uuid = UUID.randomUUID();
        PantryIngredient ingredient = new PantryIngredient();
        ingredient.setUuid(uuid);
        ingredient.setName("Test Ingredient");
        ingredient.setQuantity(5.0);

        pantryIngredientRepository.save(ingredient);

        PantryIngredient found = pantryIngredientRepository.findAllByUuid(uuid);
        assertNotNull(found);
        assertEquals("Test Ingredient", found.getName());
        assertEquals(uuid, found.getUuid());
    }

    @Test
    void testDeleteAllByUuid() {
        UUID uuid = UUID.randomUUID();
        PantryIngredient ingredient = new PantryIngredient();
        ingredient.setUuid(uuid);
        ingredient.setName("To Delete");

        pantryIngredientRepository.save(ingredient);
        assertNotNull(pantryIngredientRepository.findAllByUuid(uuid));

        pantryIngredientRepository.deleteAllByUuid(uuid);
        assertNull(pantryIngredientRepository.findAllByUuid(uuid));
    }
}
