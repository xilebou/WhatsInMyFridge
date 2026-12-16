package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;

import java.util.*;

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
        Collection<IngredientDTO> ingredients = pantryIngredientService.getAllIngredients();
        return candidates.stream()
                .filter(recipe -> recipeIsDoable(recipe, ingredients))
                .toList();
    }

    private boolean recipeIsDoable(RecipeDTO recipe, Collection<IngredientDTO> availableIngredients) {
        for (IngredientDTO recipeIngredient: recipe.getIngredients()) {
            if (availableIngredients.stream().noneMatch(i -> i.getGenericUuid() == recipeIngredient.getGenericUuid()))
                return false;
        }

        for (IngredientDTO ingredient : recipe.getIngredients()) {
            List<IngredientDTO> candidates = availableIngredients.stream()
                    .filter(i -> Objects.equals(i.getGenericUuid(), ingredient.getGenericUuid()))
                    .toList();
            double sum = candidates.stream().mapToDouble(IngredientDTO::getQuantity).sum();

            if (sum < ingredient.getQuantity()) return false;
        }
        return true;
    }

    public List<RecipeDTO> findRecipesContainingIngredients(List<UUID> list) {
        return recipeService.getRecipesThatContainIngredients(list).stream().toList();
    }
}
