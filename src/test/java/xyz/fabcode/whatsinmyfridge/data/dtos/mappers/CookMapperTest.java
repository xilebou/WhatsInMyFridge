package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import xyz.fabcode.whatsinmyfridge.data.dtos.CookDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class CookMapperTest {

    @Mock
    private RecipeMapper recipeMapper;
    @Mock
    private IngredientMapper ingredientMapper;

    @InjectMocks
    private CookMapper cookMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void mapToEntity() {
        UUID uuid = UUID.randomUUID();
        LocalDateTime time = LocalDateTime.now();
        IngredientDTO ingredientDTO = IngredientDTO.builder().uuid(UUID.randomUUID().toString()).quantity(1.0).build();
        RecipeDTO recipeDTO = RecipeDTO.builder().uuid(UUID.randomUUID()).build();
        
        CookDTO cookDTO = CookDTO.builder()
                .uuid(uuid)
                .time(time)
                .ingredients(List.of(ingredientDTO))
                .recipeDTO(recipeDTO)
                .build();

        PantryIngredient entityIngredient = new PantryIngredient();
        entityIngredient.setQuantity(1.0);
        
        when(ingredientMapper.mapToEntity(ingredientDTO)).thenReturn(entityIngredient);

        Cook cook = cookMapper.mapToEntity(cookDTO);

        assertEquals(uuid, cook.getUuid());
        assertEquals(time, cook.getTime());
        assertEquals(1, cook.getIngredients().size());
        assertEquals(1.0, cook.getIngredients().iterator().next().getQuantityUsed());
    }

    @Test
    void mapToDto() {
        UUID uuid = UUID.randomUUID();
        LocalDateTime time = LocalDateTime.now();
        
        Cook cook = new Cook();
        cook.setUuid(uuid);
        cook.setTime(time);
        
        CookIngredient cookIngredient = new CookIngredient();
        PantryIngredient ingredient = new PantryIngredient();
        cookIngredient.setIngredient(ingredient);
        cook.setIngredients(List.of(cookIngredient));
        
        Recipe recipe = new Recipe();
        cook.setRecipe(recipe);
        
        IngredientDTO ingredientDTO = IngredientDTO.builder().name("Test").build();
        RecipeDTO recipeDTO = RecipeDTO.builder().name("Test Recipe").build();
        
        when(ingredientMapper.mapToDto(ingredient)).thenReturn(ingredientDTO);
        when(recipeMapper.mapToDto(recipe)).thenReturn(recipeDTO);
        
        CookDTO cookDTO = cookMapper.mapToDto(cook);
        
        assertEquals(uuid, cookDTO.getUuid());
        assertEquals(time, cookDTO.getTime());
        assertEquals(1, cookDTO.getIngredients().size());
        assertEquals(recipeDTO, cookDTO.getRecipeDTO());
    }
}
