package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
public class RecipeFinderService {
    private final RecipeService recipeService;
    private final PantryIngredientService pantryIngredientService;

    public RecipeFinderService(RecipeService recipeService, PantryIngredientService pantryIngredient) {
        this.recipeService = recipeService;
        this.pantryIngredientService = pantryIngredient;
    }

    public List<RecipeDTO> findRecipesPossibleWithIngredient(List<UUID> pantryIngredientUuid) {
        Collection<RecipeDTO> candidates = recipeService.getRecipesThatContainIngredients(pantryIngredientUuid);
        Collection<IngredientDTO> ingredients = pantryIngredientUuid.stream()
                .map(pantryIngredientService::getIngredientWithUuid)
                .toList();
        return candidates.stream()
                .filter(recipe -> recipeIsDoable(recipe, ingredients))
                .toList();
    }

    private boolean recipeIsDoable(RecipeDTO recipe, Collection<IngredientDTO> ingredientDTOS) {
        return true; // or implement actual check
    }
}
