package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;

import java.util.List;

@Component
public class RecipeMapper {

    public RecipeDTO mapToDto(Recipe recipe) {
        return RecipeDTO.builder()
                .uuid(recipe.getUuid())
                .imageURL(recipe.getImageURL())
                .instructions(recipe.getInstructions())
                .name(recipe.getName())
                .ingredients(recipe.getIngredients() != null ? recipe.getIngredients().stream()
                        .map(Ingredient::getName)
                        .toList() : List.of())
                .build();
    }

    public Recipe mapToEntity(RecipeDTO recipeDTO, List<Ingredient> ingredients) {
        Recipe recipe = new Recipe();
        recipe.setImageURL(recipeDTO.getImageURL());
        recipe.setIngredients(ingredients);
        recipe.setInstructions(recipeDTO.getInstructions());
        recipe.setName(recipeDTO.getName());
        recipe.setUuid(recipeDTO.getUuid());

        return recipe;
    }
}
