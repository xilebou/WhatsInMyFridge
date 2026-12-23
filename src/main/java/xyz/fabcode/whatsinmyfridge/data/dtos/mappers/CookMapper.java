package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.dtos.CookDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Cook;
import xyz.fabcode.whatsinmyfridge.data.entities.CookIngredient;

import java.util.List;

@Component
public class CookMapper {
    private final RecipeMapper recipeMapper;
    private final IngredientMapper ingredientMapper;

    public CookMapper(RecipeMapper recipeMapper, IngredientMapper ingredientMapper) {
        this.recipeMapper = recipeMapper;
        this.ingredientMapper = ingredientMapper;
    }

    public Cook mapToEntity(CookDTO cookDTO) {
        Cook cook = new Cook();
        List<CookIngredient> cookIngredients = cookDTO.getIngredients().stream()
                .map(ingredientMapper::mapToEntity)
                .map(i -> {
                    CookIngredient cookIngredient = new CookIngredient();
                    cookIngredient.setQuantityUsed(i.getQuantity());
                    cookIngredient.setCook(cook);
                    cookIngredient.setIngredient(i);
                    return cookIngredient;
                })
                .toList();
        cook.setIngredients(cookIngredients);
        cook.setTime(cookDTO.getTime());
        cook.setUuid(cookDTO.getUuid());
        return cook;
    }

    public CookDTO mapToDto(Cook cook) {
        List<IngredientDTO> ingredientDTOList = cook.getIngredients().stream()
                .map(CookIngredient::getIngredient)
                .map(ingredientMapper::mapToDto)
                .toList();

        RecipeDTO recipeDTO = recipeMapper.mapToDto(cook.getRecipe());

        return CookDTO.builder()
                .uuid(cook.getUuid())
                .ingredients(ingredientDTOList)
                .time(cook.getTime())
                .recipeDTO(recipeDTO)
                .build();
    }
}
