package xyz.fabcode.whatsinmyfridge;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.entities.User;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;
import xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryIngredientRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.RecipeRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class Seeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PantryRepository pantryRepository;
    private final IngredientRepository ingredientRepository;
    private final PantryIngredientRepository pantryIngredientRepository;
    private final RecipeRepository recipeRepository;
    private final PasswordEncoder passwordEncoder;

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
        user.setUuid(UUID.randomUUID());
        user.setPasswordHash(passwordEncoder.encode("password"));
        user.setEnabled(true);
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
        pantryIngredient1.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ftiimg.tistatic.com%2Ffp%2F1%2F007%2F684%2Fnatural-farm-fresh-rich-in-proteins-calcium-hygienically-packed-white-cow-milk-623.jpg&f=1&nofb=1&ipt=140a88428e7958481b8f08a051c2081731b21cc8930fb5d4d2323c9a42fef7b4&ipo=images");
        pantryIngredientRepository.save(pantryIngredient1);

        PantryIngredient pantryIngredient2 = new PantryIngredient();
        pantryIngredient2.setUuid(UUID.randomUUID());
        pantryIngredient2.setName("Eggs");
        pantryIngredient2.setQuantity(12.0);
        pantryIngredient2.setExpirationDate(LocalDate.now().plusDays(10));
        pantryIngredient2.setPantry(pantry);
        pantryIngredient2.setGeneric(eggs);
        pantryIngredient2.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2F1.bp.blogspot.com%2F-GqmEmnKLa9I%2FUwkmNko962I%2FAAAAAAAABbk%2FiHep7HG9G4s%2Fs1600%2Fscrambled2.jpg&f=1&nofb=1&ipt=57ca07ab5f024896c36cc07fa7052df423221a8e565fac832678346e96719855&ipo=images");
        pantryIngredientRepository.save(pantryIngredient2);

        PantryIngredient pantryIngredient3 = new PantryIngredient();
        pantryIngredient3.setUuid(UUID.randomUUID());
        pantryIngredient3.setName("Cheese");
        pantryIngredient3.setQuantity(250.0);
        pantryIngredient3.setExpirationDate(LocalDate.now().plusDays(14));
        pantryIngredient3.setPantry(pantry);
        pantryIngredient3.setGeneric(cheese);
        pantryIngredient3.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ftse1.mm.bing.net%2Fth%2Fid%2FOIP.dcRG6XEi4HquYrjaDO9SGAHaEK%3Fpid%3DApi&f=1&ipt=e9409fc328ec3e71f2e41dd799092e760843b67702000793975eaa972c155c02&ipo=images");
        pantryIngredientRepository.save(pantryIngredient3);

        PantryIngredient pantryIngredient4 = new PantryIngredient();
        pantryIngredient4.setUuid(UUID.randomUUID());
        pantryIngredient4.setName("Butter");
        pantryIngredient4.setQuantity(200.0);
        pantryIngredient4.setExpirationDate(LocalDate.now().plusDays(30));
        pantryIngredient4.setPantry(pantry);
        pantryIngredient4.setGeneric(butter);
        pantryIngredient4.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fpngimg.com%2Fuploads%2Fbutter%2Fbutter_PNG96689.png&f=1&nofb=1&ipt=179899363c8ad68ce1084c9422cbdbfe9a03d86a289159086667369eb6b4384f&ipo=images");
        pantryIngredientRepository.save(pantryIngredient4);

        PantryIngredient pantryIngredient5 = new PantryIngredient();
        pantryIngredient5.setUuid(UUID.randomUUID());
        pantryIngredient5.setName("Flour");
        pantryIngredient5.setQuantity(10.0);
        pantryIngredient5.setExpirationDate(LocalDate.now().plusDays(90));
        pantryIngredient5.setPantry(pantry);
        pantryIngredient5.setGeneric(flour);
        pantryIngredient5.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwww.gannett-cdn.com%2Fpresto%2F2020%2F04%2F27%2FUSAT%2Fe88332ed-9706-454f-b95c-a3cc7afba395-flour.jpg%3Fcrop%3D2111%2C1188%2Cx9%2Cy0%26width%3D1600%26height%3D800%26fit%3Dbounds&f=1&nofb=1&ipt=2006bd303bf5a364c2e603e191521f2c583b1799925c946720bc1ff86f5b8f47&ipo=images");
        pantryIngredientRepository.save(pantryIngredient5);

        RecipeIngredient pancakesFlour = new RecipeIngredient();
        pancakesFlour.setIngredient(flour);
        pancakesFlour.setQuantityRequired(200.0);

        RecipeIngredient pancakesMilk = new RecipeIngredient();
        pancakesMilk.setIngredient(milk);
        pancakesMilk.setQuantityRequired(0.2);

        RecipeIngredient pancakesEggs = new RecipeIngredient();
        pancakesEggs.setIngredient(eggs);
        pancakesEggs.setQuantityRequired(2.0);

        RecipeIngredient pancakesButter = new RecipeIngredient();
        pancakesButter.setIngredient(butter);
        pancakesButter.setQuantityRequired(50.0);

        Recipe pancakes = new Recipe();
        pancakes.setUuid(UUID.randomUUID());
        pancakes.setName("Pancakes");
        pancakes.setInstructions("Mix flour, milk, eggs, and butter. Cook on a hot griddle until golden brown.");
        pancakes.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwww.kingarthurbaking.com%2Fsites%2Fdefault%2Ffiles%2Frecipe_legacy%2F%2F32-3-large.jpg&f=1&nofb=1&ipt=e9409fc328ec3e71f2e41dd799092e760843b67702000793975eaa972c155c02&ipo=images");
        pancakes.setIngredients(List.of(pancakesFlour, pancakesMilk, pancakesEggs, pancakesButter));
        pancakes.setPreparationTime(20);
        pancakes.setCookTime(30);
        pancakes.setPortions(6);
        recipeRepository.save(pancakes);

        RecipeIngredient omeletEggs = new RecipeIngredient();
        omeletEggs.setIngredient(eggs);
        omeletEggs.setQuantityRequired(3.0);

        RecipeIngredient omeletButter = new RecipeIngredient();
        omeletButter.setIngredient(butter);
        omeletButter.setQuantityRequired(10.0);

        RecipeIngredient omeletCheese = new RecipeIngredient();
        omeletCheese.setIngredient(cheese);
        omeletCheese.setQuantityRequired(50.0);

        Recipe cheesyOmelet = new Recipe();
        cheesyOmelet.setUuid(UUID.randomUUID());
        cheesyOmelet.setName("Cheesy Omelet");
        cheesyOmelet.setInstructions("Whisk eggs, melt butter in a pan, pour in eggs, and sprinkle with cheese before folding.");
        cheesyOmelet.setImageURL("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fwww.seriouseats.com%2Fthmb%2Fh901U8111285223321509%2F1500x1125%2Ffilters%3Afill%28auto%2C1%29%2F__opt__aboutcom__coeus__resource__storage__generator__derivatives__seriouseats__2021__04__20210408-french-omelette-vicky-wasik-7-1500x1125-a131494e8ee242c7be0c594c7df810f3.jpg&f=1&nofb=1&ipt=140a88428e7958481b8f08a051c2081731b21cc8930fb5d4d2323c9a42fef7b4&ipo=images");
        cheesyOmelet.setIngredients(List.of(omeletEggs, omeletButter, omeletCheese));
        cheesyOmelet.setPreparationTime(10);
        cheesyOmelet.setCookTime(7);
        cheesyOmelet.setPortions(1);
        recipeRepository.save(cheesyOmelet);

        log.info("Seed data successfully inserted!");
    }
}

