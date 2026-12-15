package xyz.fabcode.whatsinmyfridge.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.RecipeMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;
import xyz.fabcode.whatsinmyfridge.data.repositories.RecipeRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class RecipeServiceTest {

    @Mock
    private RecipeRepository recipeRepository;

    @Mock
    private IngredientService ingredientService;

    @Mock
    private RecipeMapper recipeMapper;

    @InjectMocks
    private RecipeService recipeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllRecipes() {
        Recipe recipe = new Recipe();
        recipe.setName("Pancakes");
        RecipeDTO dto = RecipeDTO.builder().name("Pancakes").build();

        when(recipeRepository.findAll()).thenReturn(List.of(recipe));
        when(recipeMapper.mapToDto(recipe)).thenReturn(dto);

        Collection<RecipeDTO> result = recipeService.getAllRecipes();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Pancakes", result.iterator().next().getName());
        verify(recipeRepository, times(1)).findAll();
    }

    @Test
    void getRecipeByUuid() {
        UUID uuid = UUID.randomUUID();
        Recipe recipe = new Recipe();
        recipe.setUuid(uuid);
        recipe.setName("Pancakes");
        RecipeDTO dto = RecipeDTO.builder().uuid(uuid).name("Pancakes").build();

        when(recipeRepository.findFirstByUuid(uuid)).thenReturn(recipe);
        when(recipeMapper.mapToDto(recipe)).thenReturn(dto);

        RecipeDTO result = recipeService.getRecipeByUuid(uuid);

        assertNotNull(result);
        assertEquals(uuid, result.getUuid());
        assertEquals("Pancakes", result.getName());
    }

    @Test
    void getRecipeByUuidNotFound() {
        UUID uuid = UUID.randomUUID();
        when(recipeRepository.findFirstByUuid(uuid)).thenReturn(null);

        RecipeDTO result = recipeService.getRecipeByUuid(uuid);

        assertNull(result);
    }

//    @Test
//    void createRecipe() {
//        UUID uuid = UUID.randomUUID();
//        RecipeDTO inputDto = RecipeDTO.builder()
//                .name("Pancakes")
//                .instructions("Mix and cook")
//                .ingredients(List.of(xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO.builder().name("Flour").build()))
//                .build();
//
//        Recipe recipe = new Recipe();
//        recipe.setName("Pancakes");
//
//        Recipe savedRecipe = new Recipe();
//        savedRecipe.setUuid(uuid);
//        savedRecipe.setName("Pancakes");
//
//        RecipeDTO outputDto = RecipeDTO.builder()
//                .uuid(uuid)
//                .name("Pancakes")
//                .instructions("Mix and cook")
//                .ingredients(List.of(xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO.builder().name("Flour").build()))
//                .build();
//
//        xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient recipeIngredient = new xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient();
//        Ingredient existingIngredient = new Ingredient();
//        existingIngredient.setName("Flour");
//        recipeIngredient.setIngredient(existingIngredient);
//
//        when(ingredientService.resolveRecipeIngredients(any())).thenReturn(List.of(recipeIngredient));
//        when(recipeMapper.mapToEntity(eq(inputDto), any(List.class))).thenReturn(recipe);
//        when(recipeRepository.save(recipe)).thenReturn(savedRecipe);
//        when(recipeMapper.mapToDto(savedRecipe)).thenReturn(outputDto);
//
//        RecipeDTO result = recipeService.createRecipe(inputDto);
//
//        assertNotNull(result);
//        assertEquals(uuid, result.getUuid());
//        assertEquals("Pancakes", result.getName());
//        verify(recipeRepository, times(1)).save(recipe);
//    }

//    @Test
//    void updateRecipe() {
//        UUID uuid = UUID.randomUUID();
//        Recipe existing = new Recipe();
//        existing.setId(1L);
//        existing.setUuid(uuid);
//
//        RecipeDTO inputDto = RecipeDTO.builder()
//                .name("Updated Pancakes")
//                .instructions("Mix well")
//                .ingredients(List.of(xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO.builder().name("Milk").build()))
//                .build();
//
//        Recipe mappedRecipe = new Recipe();
//        mappedRecipe.setName("Updated Pancakes");
//
//        Recipe savedRecipe = new Recipe();
//        savedRecipe.setId(1L);
//        savedRecipe.setUuid(uuid);
//        savedRecipe.setName("Updated Pancakes");
//
//        RecipeDTO outputDto = RecipeDTO.builder()
//                .uuid(uuid)
//                .name("Updated Pancakes")
//                .build();
//
//        when(recipeRepository.findFirstByUuid(uuid)).thenReturn(existing);
//        when(ingredientService.resolveRecipeIngredients(any())).thenReturn(List.of());
//        when(recipeMapper.mapToEntity(eq(inputDto), any(List.class))).thenReturn(mappedRecipe);
//        when(recipeRepository.save(mappedRecipe)).thenReturn(savedRecipe);
//        when(recipeMapper.mapToDto(savedRecipe)).thenReturn(outputDto);
//
//        RecipeDTO result = recipeService.updateRecipe(uuid, inputDto);
//
//        assertNotNull(result);
//        assertEquals("Updated Pancakes", result.getName());
//        assertEquals(1L, mappedRecipe.getId());
//        verify(recipeRepository, times(1)).save(mappedRecipe);
//    }

    @Test
    void updateRecipeNotFound() {
        UUID uuid = UUID.randomUUID();
        RecipeDTO inputDto = RecipeDTO.builder().name("Pancakes").build();

        when(recipeRepository.findFirstByUuid(uuid)).thenReturn(null);

        RecipeDTO result = recipeService.updateRecipe(uuid, inputDto);

        assertNull(result);
        verify(recipeRepository, never()).save(any());
    }

    @Test
    void deleteRecipe() {
        UUID uuid = UUID.randomUUID();
        Recipe existing = new Recipe();
        existing.setUuid(uuid);

        when(recipeRepository.findFirstByUuid(uuid)).thenReturn(existing);
        doNothing().when(recipeRepository).delete(existing);

        recipeService.deleteRecipe(uuid);

        verify(recipeRepository, times(1)).delete(existing);
    }

    @Test
    void deleteRecipeNotFound() {
        UUID uuid = UUID.randomUUID();

        when(recipeRepository.findFirstByUuid(uuid)).thenReturn(null);

        recipeService.deleteRecipe(uuid);

        verify(recipeRepository, never()).delete(any());
    }
}
