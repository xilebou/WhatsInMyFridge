package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;
import xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient;

import java.util.List;

@Component
public class RecipeMapper {

    private final IngredientMapper ingredientMapper;

    public RecipeMapper(IngredientMapper ingredientMapper) {
        this.ingredientMapper = ingredientMapper;
    }

    public RecipeDTO mapToDto(Recipe recipe) {
        return RecipeDTO.builder()
                .uuid(recipe.getUuid())
                .imageURL(recipe.getImageURL())
                .instructions(recipe.getInstructions())
                .name(recipe.getName())
                .ingredients(recipe.getIngredients() != null ? recipe.getIngredients().stream()
                        .map(ri -> IngredientDTO.builder()
                                .uuid(ri.getIngredient().getUuid() != null ? ri.getIngredient().getUuid().toString() : null)
                                .name(ri.getIngredient().getName())
                                .description(ri.getIngredient().getDescription())
                                .unit(ri.getIngredient().getUnit() != null ? ri.getIngredient().getUnit().toString() : null)
                                .quantity(ri.getQuantityRequired())
                                .genericUuid(ri.getIngredient().getUuid())
                                .build())
                        .toList() : List.of())
                .build();
    }

    public Recipe mapToEntity(RecipeDTO recipeDTO, List<RecipeIngredient> recipeIngredients) {
        Recipe recipe = new Recipe();
        recipe.setImageURL(recipeDTO.getImageURL());
        if (recipeIngredients != null) {
            recipeIngredients.forEach(ri -> ri.setRecipe(recipe));
            recipe.setIngredients(recipeIngredients);
        } else {
            recipe.setIngredients(List.of());
        }
        recipe.setInstructions(recipeDTO.getInstructions());
        recipe.setName(recipeDTO.getName());
        recipe.setUuid(recipeDTO.getUuid());

        return recipe;
    }
}
