package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.CookDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.CookMapper;
import xyz.fabcode.whatsinmyfridge.data.repositories.CookRepository;
import xyz.fabcode.whatsinmyfridge.services.exceptions.InsufficientIngredientAmountException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

@Service
public class RecipeCookerService {
    private final RecipeService recipeService;
    private final PantryIngredientService pantryIngredientService;
    private final CookRepository cookRepository;
    private final CookMapper cookMapper;

    public RecipeCookerService(RecipeService recipeService, PantryIngredientService pantryIngredientService, CookRepository cookRepository, CookMapper cookMapper) {
        this.recipeService = recipeService;
        this.pantryIngredientService = pantryIngredientService;
        this.cookRepository = cookRepository;
        this.cookMapper = cookMapper;
    }

    public boolean canDoRecipeFully(UUID recipeUuid) {
        RecipeDTO recipe = recipeService.getRecipeByUuid(recipeUuid);
        try {
            getIngredientsNecessaryForRecipe(recipe);
        } catch (InsufficientIngredientAmountException e) {
            return false;
        }
        return true;
    }

    public boolean cookRecipe(UUID recipeUuid) {
        RecipeDTO recipe = recipeService.getRecipeByUuid(recipeUuid);
        Collection<IngredientDTO> ingredientsNecessary;
        try {
            ingredientsNecessary = getIngredientsNecessaryForRecipe(recipe, false);
        } catch (InsufficientIngredientAmountException e) {
            return false;
        }
        CookDTO cookDTO = CookDTO.builder().uuid(UUID.randomUUID())
                .ingredients(ingredientsNecessary)
                .time(LocalDateTime.now())
                .recipeDTO(recipe)
                .build();

        cookRepository.save(cookMapper.mapToEntity(cookDTO));
        ingredientsNecessary.forEach(recipeIngredient -> {
            pantryIngredientService.updatePantryIngredient(UUID.fromString(recipeIngredient.getUuid()), (ingredient) -> {
                ingredient.setQuantity(ingredient.getQuantity() - recipeIngredient.getQuantity());
                if (ingredient.getQuantity() <= 0) ingredient.setQuantity(0);
                return ingredient;
            });
        });
        return true;
    }

    private Collection<IngredientDTO> getIngredientsNecessaryForRecipe(RecipeDTO recipeDTO) throws InsufficientIngredientAmountException {
        return getIngredientsNecessaryForRecipe(recipeDTO, true);
    }

    private Collection<IngredientDTO> getIngredientsNecessaryForRecipe(RecipeDTO recipeDTO, boolean force) throws InsufficientIngredientAmountException {
        Collection<IngredientDTO> ingredients = new ArrayList<>();
        for (IngredientDTO i : recipeDTO.getIngredients()) {
            IngredientDTO pantryIngredient = pantryIngredientService.getIngredientFromGenericUuid(UUID.fromString(i.getUuid()));
            if (force && pantryIngredient.getQuantity() < i.getQuantity()) throw new InsufficientIngredientAmountException();
            pantryIngredient.setQuantity(i.getQuantity());
            ingredients.add(pantryIngredient);
        }
        return ingredients;
    }

    public boolean unCookRecipe(UUID recipeUuid) {
        RecipeDTO recipe = recipeService.getRecipeByUuid(recipeUuid);
        return false;
    }
}
