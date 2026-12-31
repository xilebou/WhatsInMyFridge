package xyz.fabcode.whatsinmyfridge.controller;

import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.services.RecipeCookerService;
import xyz.fabcode.whatsinmyfridge.services.RecipeFinderService;
import xyz.fabcode.whatsinmyfridge.services.RecipeService;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService recipeService;
    private final RecipeFinderService recipeFinderService;
    private final RecipeCookerService recipeCookerService;

    public RecipeController(RecipeService recipeService, RecipeFinderService recipeFinderService, RecipeCookerService recipeCookerService) {
        this.recipeService = recipeService;
        this.recipeFinderService = recipeFinderService;
        this.recipeCookerService = recipeCookerService;
    }

    @GetMapping
    public ResponseEntity<Collection<RecipeDTO>> getAllRecipes() {
        return ResponseEntity.ok(recipeService.getAllRecipes());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<RecipeDTO> getRecipeByUuid(@PathVariable UUID uuid) {
        RecipeDTO recipeDTO = recipeService.getRecipeByUuid(uuid);
        if (recipeDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(recipeDTO);
    }

    @PostMapping
    public ResponseEntity<RecipeDTO> createRecipe(@RequestBody RecipeDTO recipeDTO) {
        RecipeDTO created = recipeService.createRecipe(recipeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<RecipeDTO> updateRecipe(@PathVariable UUID uuid, @RequestBody RecipeDTO recipeDTO) {
        RecipeDTO updated = recipeService.updateRecipe(uuid, recipeDTO);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable UUID uuid) {
        recipeService.deleteRecipe(uuid);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<RecipeDTO>> getPossibleRecipesFromMyIngredients() {
        return ResponseEntity.status(200).body(recipeFinderService.findRecipePossibleWithAllIngredients());
    }
    @GetMapping("/search")
    public ResponseEntity<List<RecipeDTO>> getPossibleRecipesFromIngredients(@RequestParam(required = true) UUID[] pantryIngredientUuid, boolean strict) {
        if (pantryIngredientUuid == null) {
            return ResponseEntity.status(HttpStatus.OK).body(List.of());
        }
        List<RecipeDTO> foundRecipes;

        if (strict) {
            foundRecipes = recipeFinderService.findRecipesPossibleWithIngredient(Arrays.stream(pantryIngredientUuid).toList());
        } else {
            foundRecipes = recipeFinderService.findRecipesContainingIngredients(Arrays.stream(pantryIngredientUuid).toList());
        }
        return ResponseEntity.status(HttpStatus.OK).body(foundRecipes);
    }

    @PostMapping("/cook/{recipeUuid}")
    public ResponseEntity<Void> cookRecipe(@PathVariable UUID recipeUuid) {
        boolean success = recipeCookerService.cookRecipe(recipeUuid);
        return ResponseEntity.status(success ? 200: 400).body(null);
    }

    @PostMapping("/uncook/{recipeUuid}")
    public ResponseEntity<Void> uncook(@PathVariable UUID recipeUuid) {
        boolean success = recipeCookerService.unCookRecipe(recipeUuid);
        return ResponseEntity.status(success ? 200: 400).body(null);
    }

    @GetMapping("/cancook/{recipeUuid}")
    public ResponseEntity<Boolean> canCookRecipe(@PathVariable UUID recipeUuid) {
        boolean success = recipeCookerService.canDoRecipeFully(recipeUuid);
        return ResponseEntity.status(200).body(success);
    }
}
