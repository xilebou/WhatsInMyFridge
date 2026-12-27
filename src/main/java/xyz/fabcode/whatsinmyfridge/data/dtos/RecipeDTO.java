package xyz.fabcode.whatsinmyfridge.data.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Collection;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
public class RecipeDTO {
    private UUID uuid;
    private String imageURL;
    private String instructions;
    private String name;
    private Collection<IngredientDTO> ingredients;
    private int portions;
    private int cookTime;
    private int preparationTime;
}
