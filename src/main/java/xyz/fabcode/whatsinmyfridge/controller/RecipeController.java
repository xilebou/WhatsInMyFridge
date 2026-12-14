package xyz.fabcode.whatsinmyfridge.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.services.RecipeService;

import java.util.Collection;
import java.util.UUID;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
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
}
