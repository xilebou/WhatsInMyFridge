package xyz.fabcode.whatsinmyfridge.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.tomcat.RemoteIp;
import org.springframework.jmx.export.annotation.ManagedOperation;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class RecipeFinderServiceTest {
    @Mock
    private RecipeService recipeService;
    @Mock
    private PantryIngredientService pantryIngredientService;

    @InjectMocks
    private RecipeFinderService recipeFinderService;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void givenNeededIngredientsAndOneRecipe_whenfindRecipes_thenReturnDoableRecipe() {
        UUID flourUuid = UUID.randomUUID();
        UUID eggUuid = UUID.randomUUID();
        UUID genericFlourUuid = UUID.randomUUID();
        UUID genericEggUuid = UUID.randomUUID();
        RecipeDTO recipeDTO = RecipeDTO.builder()
                .name("Pancakes")
                .instructions("Mix and cook")
                .ingredients(List.of(
                        IngredientDTO.builder().name("Flour").uuid(String.valueOf(flourUuid)).genericUuid(genericFlourUuid).quantity(200).build(),
                        IngredientDTO.builder().name("Eggs").uuid(String.valueOf(eggUuid)).genericUuid(genericEggUuid).quantity(2).build()
                ))
                .build();
        IngredientDTO flour = IngredientDTO.builder().genericUuid(genericFlourUuid).quantity(200).build();
        IngredientDTO eggs = IngredientDTO.builder().genericUuid(genericEggUuid).quantity(12).build();
        when(recipeService.getRecipesThatContainIngredients(any())).thenReturn(List.of(recipeDTO));
        when(pantryIngredientService.getAllIngredients()).thenReturn(List.of(flour, eggs));

        List<RecipeDTO> recipes = recipeFinderService.findRecipesPossibleWithIngredient(List.of(flourUuid, eggUuid));

        assertTrue(recipes.contains(recipeDTO));
    }

    @Test
    void givenNotEnoughIngredientAndOneRecipe_whenfindRecipes_thenReturnNoRecipe() {
        UUID flourUuid = UUID.randomUUID();
        UUID eggUuid = UUID.randomUUID();
        UUID genericFlourUuid = UUID.randomUUID();
        UUID genericEggUuid = UUID.randomUUID();
        RecipeDTO recipeDTO = RecipeDTO.builder()
                .name("Pancakes")
                .instructions("Mix and cook")
                .ingredients(List.of(
                        IngredientDTO.builder().name("Flour").uuid(String.valueOf(flourUuid)).genericUuid(genericFlourUuid).quantity(200).build(),
                        IngredientDTO.builder().name("Eggs").uuid(String.valueOf(eggUuid)).genericUuid(genericEggUuid).quantity(2).build()
                ))
                .build();
        IngredientDTO flour = IngredientDTO.builder().genericUuid(genericFlourUuid).quantity(2).build();
        IngredientDTO eggs = IngredientDTO.builder().genericUuid(genericEggUuid).quantity(12).build();
        when(recipeService.getRecipesThatContainIngredients(any())).thenReturn(List.of(recipeDTO));
        when(pantryIngredientService.getAllIngredients()).thenReturn(List.of(flour, eggs));

        List<RecipeDTO> recipes = recipeFinderService.findRecipesPossibleWithIngredient(List.of(flourUuid, eggUuid));

        assertFalse(recipes.contains(recipeDTO));
    }

    @Test
    void givenMissingIngredientAndOneRecipe_whenfindRecipes_thenReturnNoRecipe() {
        UUID flourUuid = UUID.randomUUID();
        UUID eggUuid = UUID.randomUUID();
        UUID genericFlourUuid = UUID.randomUUID();
        UUID genericEggUuid = UUID.randomUUID();
        RecipeDTO recipeDTO = RecipeDTO.builder()
                .name("Pancakes")
                .instructions("Mix and cook")
                .ingredients(List.of(
                        IngredientDTO.builder().name("Flour").uuid(String.valueOf(flourUuid)).genericUuid(genericFlourUuid).quantity(200).build(),
                        IngredientDTO.builder().name("Eggs").uuid(String.valueOf(eggUuid)).genericUuid(genericEggUuid).quantity(2).build()
                ))
                .build();
        IngredientDTO eggs = IngredientDTO.builder().genericUuid(genericEggUuid).quantity(12).build();
        when(recipeService.getRecipesThatContainIngredients(any())).thenReturn(List.of(recipeDTO));
        when(pantryIngredientService.getAllIngredients()).thenReturn(List.of(eggs));

        List<RecipeDTO> recipes = recipeFinderService.findRecipesPossibleWithIngredient(List.of(flourUuid, eggUuid));

        assertFalse(recipes.contains(recipeDTO));
    }
}