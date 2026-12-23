package xyz.fabcode.whatsinmyfridge.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.services.RecipeCookerService;
import xyz.fabcode.whatsinmyfridge.services.RecipeService;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class RecipeControllerTest {

    @Mock
    private RecipeService recipeService;
    @Mock
    private RecipeCookerService recipeCookerService;

    @InjectMocks
    private RecipeController recipeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllRecipes() {
        when(recipeService.getAllRecipes()).thenReturn(Collections.emptyList());

        ResponseEntity<Collection<RecipeDTO>> response = recipeController.getAllRecipes();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void getRecipeByUuid() {
        UUID uuid = UUID.randomUUID();
        RecipeDTO dto = RecipeDTO.builder()
                .uuid(uuid)
                .name("Pancakes")
                .instructions("Mix and bake")
                .ingredients(List.of(IngredientDTO.builder().name("Flour").build(), IngredientDTO.builder().name("Milk").build()))
                .build();

        when(recipeService.getRecipeByUuid(uuid)).thenReturn(dto);

        ResponseEntity<RecipeDTO> response = recipeController.getRecipeByUuid(uuid);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
    }

    @Test
    void getRecipeByUuidNotFound() {
        UUID uuid = UUID.randomUUID();
        when(recipeService.getRecipeByUuid(uuid)).thenReturn(null);

        ResponseEntity<RecipeDTO> response = recipeController.getRecipeByUuid(uuid);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void createRecipe() {
        RecipeDTO dto = RecipeDTO.builder()
                .name("Pancakes")
                .instructions("Mix and bake")
                .ingredients(List.of(IngredientDTO.builder().name("Flour").build(), IngredientDTO.builder().name("Milk").build()))
                .build();

        RecipeDTO createdDto = RecipeDTO.builder()
                .uuid(UUID.randomUUID())
                .name("Pancakes")
                .instructions("Mix and bake")
                .ingredients(List.of(IngredientDTO.builder().name("Flour").build(), IngredientDTO.builder().name("Milk").build()))
                .build();

        when(recipeService.createRecipe(any(RecipeDTO.class))).thenReturn(createdDto);

        ResponseEntity<RecipeDTO> response = recipeController.createRecipe(dto);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdDto, response.getBody());
        verify(recipeService, times(1)).createRecipe(dto);
    }

    @Test
    void updateRecipe() {
        UUID uuid = UUID.randomUUID();
        RecipeDTO dto = RecipeDTO.builder()
                .uuid(uuid)
                .name("Pancakes")
                .instructions("Mix and bake")
                .ingredients(List.of(IngredientDTO.builder().name("Flour").build(), IngredientDTO.builder().name("Milk").build()))
                .build();

        when(recipeService.updateRecipe(eq(uuid), any(RecipeDTO.class))).thenReturn(dto);

        ResponseEntity<RecipeDTO> response = recipeController.updateRecipe(uuid, dto);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
        verify(recipeService, times(1)).updateRecipe(eq(uuid), eq(dto));
    }

    @Test
    void updateRecipeNotFound() {
        UUID uuid = UUID.randomUUID();
        RecipeDTO dto = RecipeDTO.builder().name("Pancakes").build();

        when(recipeService.updateRecipe(eq(uuid), any(RecipeDTO.class))).thenReturn(null);

        ResponseEntity<RecipeDTO> response = recipeController.updateRecipe(uuid, dto);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void deleteRecipe() {
        UUID uuid = UUID.randomUUID();
        doNothing().when(recipeService).deleteRecipe(uuid);

        ResponseEntity<Void> response = recipeController.deleteRecipe(uuid);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(recipeService, times(1)).deleteRecipe(uuid);
    }

    @Test
    void cookRecipeSuccess() {
        UUID uuid = UUID.randomUUID();
        when(recipeCookerService.cookRecipe(uuid)).thenReturn(true);

        ResponseEntity<Void> response = recipeController.cookRecipe(uuid);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(recipeCookerService, times(1)).cookRecipe(uuid);
    }

    @Test
    void cookRecipeFailure() {
        UUID uuid = UUID.randomUUID();
        when(recipeCookerService.cookRecipe(uuid)).thenReturn(false);

        ResponseEntity<Void> response = recipeController.cookRecipe(uuid);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(recipeCookerService, times(1)).cookRecipe(uuid);
    }
}
