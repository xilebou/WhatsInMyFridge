package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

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

    public List<RecipeDTO> findRecipePossibleWithAllIngredients() {
        List<UUID> allIngredients = pantryIngredientService.getAllIngredients().stream()
                .map(IngredientDTO::getGenericUuid)
                .toList();
        return findRecipesPossibleWithIngredient(allIngredients);
    }

    private boolean recipeIsDoable(RecipeDTO recipe, Collection<IngredientDTO> availableIngredients) {
        for (IngredientDTO recipeIngredient: recipe.getIngredients()) {
            UUID genericUuid = recipeIngredient.getGenericUuid() != null
                    ? recipeIngredient.getGenericUuid()
                    : (recipeIngredient.getUuid() != null ? UUID.fromString(recipeIngredient.getUuid()) : null);

            if (availableIngredients.stream().noneMatch(
                    i -> Objects.equals(i.getGenericUuid(), genericUuid)))
                return false;
        }

        for (IngredientDTO ingredient : recipe.getIngredients()) {
            UUID genericUuid = ingredient.getGenericUuid() != null
                    ? ingredient.getGenericUuid()
                    : (ingredient.getUuid() != null ? UUID.fromString(ingredient.getUuid()) : null);

            List<IngredientDTO> candidates = availableIngredients.stream()
                    .filter(i -> Objects.equals(i.getGenericUuid(), genericUuid))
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
