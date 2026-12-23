package xyz.fabcode.whatsinmyfridge.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import xyz.fabcode.whatsinmyfridge.data.dtos.CookDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.CookMapper;
import xyz.fabcode.whatsinmyfridge.data.repositories.CookRepository;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RecipeCookerServiceTest {

    @Mock
    private RecipeService recipeService;
    @Mock
    private PantryIngredientService pantryIngredientService;
    @Mock
    private CookRepository cookRepository;
    @Mock
    private CookMapper cookMapper;

    @InjectMocks
    private RecipeCookerService recipeCookerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void cookRecipeSuccess() {
        UUID recipeUuid = UUID.randomUUID();
        UUID ingredientUuid = UUID.randomUUID();

        RecipeDTO recipe = RecipeDTO.builder()
                .uuid(recipeUuid)
                .ingredients(List.of(IngredientDTO.builder().uuid(ingredientUuid.toString()).quantity(1.0).build()))
                .build();

        IngredientDTO pantryIngredient = IngredientDTO.builder()
                .uuid(ingredientUuid.toString())
                .quantity(5.0)
                .build();

        when(recipeService.getRecipeByUuid(recipeUuid)).thenReturn(recipe);
        when(pantryIngredientService.getIngredientFromGenericUuid(ingredientUuid)).thenReturn(pantryIngredient);

        boolean success = recipeCookerService.cookRecipe(recipeUuid);

        assertTrue(success);
        verify(cookRepository, times(1)).save(any());
    }

    @Test
    void givenPantryWithEnoughIngredient_whenCookRecipe_thenIngredientsNecessaryRemoved() {
        UUID recipeUuid = UUID.randomUUID();
        UUID ingredientUuid = UUID.randomUUID();

        RecipeDTO recipe = RecipeDTO.builder()
                .uuid(recipeUuid)
                .ingredients(List.of(IngredientDTO.builder().uuid(ingredientUuid.toString()).quantity(1.0).build()))
                .build();

        IngredientDTO pantryIngredient = IngredientDTO.builder()
                .uuid(ingredientUuid.toString())
                .quantity(5.0)
                .build();

        when(recipeService.getRecipeByUuid(recipeUuid)).thenReturn(recipe);
        when(pantryIngredientService.getIngredientFromGenericUuid(ingredientUuid)).thenReturn(pantryIngredient);

        boolean success = recipeCookerService.cookRecipe(recipeUuid);

        assertTrue(success);
        verify(pantryIngredientService, times(1))
                .updatePantryIngredient(any(), any());
        verify(cookRepository, times(1)).save(any());
    }

    @Test
    void cookRecipeInsufficientIngredients() {
        UUID recipeUuid = UUID.randomUUID();
        UUID ingredientUuid = UUID.randomUUID();

        RecipeDTO recipe = RecipeDTO.builder()
                .uuid(recipeUuid)
                .ingredients(List.of(IngredientDTO.builder().uuid(ingredientUuid.toString()).quantity(10.0).build()))
                .build();

        IngredientDTO pantryIngredient = IngredientDTO.builder()
                .uuid(ingredientUuid.toString())
                .quantity(5.0)
                .build();

        when(recipeService.getRecipeByUuid(recipeUuid)).thenReturn(recipe);
        when(pantryIngredientService.getIngredientFromGenericUuid(ingredientUuid)).thenReturn(pantryIngredient);

        boolean success = recipeCookerService.cookRecipe(recipeUuid);

        assertFalse(success);
        verify(cookRepository, never()).save(any());
    }

    @Test
    void cookRecipeRecipeNotFound() {
        UUID recipeUuid = UUID.randomUUID();
        when(recipeService.getRecipeByUuid(recipeUuid)).thenReturn(null);

        // This will throw NullPointerException in the current implementation
        assertThrows(NullPointerException.class, () -> {
            recipeCookerService.cookRecipe(recipeUuid);
        });
    }

}
