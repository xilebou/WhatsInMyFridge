package xyz.fabcode.whatsinmyfridge;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.entities.User;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryIngredientRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.UserRepository;

import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class Seeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PantryRepository pantryRepository;
    private final IngredientRepository ingredientRepository;
    private final PantryIngredientRepository pantryIngredientRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Starting data seeding...");

        if (userRepository.count() != 0) {
            log.info("Cancelling seed because there is already data in database");
            return;
        }

        User user = new User();
        user.setUsername("testuser");
        user.setEmail("testuser@example.com");
        userRepository.save(user);

        Pantry pantry = new Pantry();
        pantry.setUuid(UUID.randomUUID());
        pantry.setUser(user);
        pantryRepository.save(pantry);

        Ingredient milk = new Ingredient();
        milk.setUuid(UUID.randomUUID());
        milk.setName("Milk");
        milk.setDescription("Fresh whole milk");
        milk.setUnit(Ingredient.QuantityUnit.L);
        ingredientRepository.save(milk);

        Ingredient eggs = new Ingredient();
        eggs.setUuid(UUID.randomUUID());
        eggs.setName("Eggs");
        eggs.setDescription("Free range eggs");
        eggs.setUnit(Ingredient.QuantityUnit.UNIT);
        ingredientRepository.save(eggs);

        Ingredient cheese = new Ingredient();
        cheese.setUuid(UUID.randomUUID());
        cheese.setName("Cheese");
        cheese.setDescription("Cheddar cheese");
        cheese.setUnit(Ingredient.QuantityUnit.G);
        ingredientRepository.save(cheese);

        Ingredient butter = new Ingredient();
        butter.setUuid(UUID.randomUUID());
        butter.setName("Butter");
        butter.setDescription("Unsalted butter");
        butter.setUnit(Ingredient.QuantityUnit.G);
        ingredientRepository.save(butter);

        Ingredient flour = new Ingredient();
        flour.setUuid(UUID.randomUUID());
        flour.setName("Flour");
        flour.setDescription("All purpose flour");
        flour.setUnit(Ingredient.QuantityUnit.G);
        ingredientRepository.save(flour);

        PantryIngredient pantryIngredient1 = new PantryIngredient();
        pantryIngredient1.setUuid(UUID.randomUUID());
        pantryIngredient1.setName("Milk");
        pantryIngredient1.setQuantity(2.0);
        pantryIngredient1.setExpirationDate(LocalDate.now().plusDays(7));
        pantryIngredient1.setPantry(pantry);
        pantryIngredient1.setGeneric(milk);
        pantryIngredientRepository.save(pantryIngredient1);

        PantryIngredient pantryIngredient2 = new PantryIngredient();
        pantryIngredient2.setUuid(UUID.randomUUID());
        pantryIngredient2.setName("Eggs");
        pantryIngredient2.setQuantity(12.0);
        pantryIngredient2.setExpirationDate(LocalDate.now().plusDays(10));
        pantryIngredient2.setPantry(pantry);
        pantryIngredient2.setGeneric(eggs);
        pantryIngredientRepository.save(pantryIngredient2);

        PantryIngredient pantryIngredient3 = new PantryIngredient();
        pantryIngredient3.setUuid(UUID.randomUUID());
        pantryIngredient3.setName("Cheese");
        pantryIngredient3.setQuantity(250.0);
        pantryIngredient3.setExpirationDate(LocalDate.now().plusDays(14));
        pantryIngredient3.setPantry(pantry);
        pantryIngredient3.setGeneric(cheese);
        pantryIngredientRepository.save(pantryIngredient3);

        PantryIngredient pantryIngredient4 = new PantryIngredient();
        pantryIngredient4.setUuid(UUID.randomUUID());
        pantryIngredient4.setName("Butter");
        pantryIngredient4.setQuantity(200.0);
        pantryIngredient4.setExpirationDate(LocalDate.now().plusDays(30));
        pantryIngredient4.setPantry(pantry);
        pantryIngredient4.setGeneric(butter);
        pantryIngredientRepository.save(pantryIngredient4);

        PantryIngredient pantryIngredient5 = new PantryIngredient();
        pantryIngredient5.setUuid(UUID.randomUUID());
        pantryIngredient5.setName("Flour");
        pantryIngredient5.setQuantity(1000.0);
        pantryIngredient5.setExpirationDate(LocalDate.now().plusDays(90));
        pantryIngredient5.setPantry(pantry);
        pantryIngredient5.setGeneric(flour);
        pantryIngredientRepository.save(pantryIngredient5);

        log.info("Seed data successfully inserted!");
    }
}

