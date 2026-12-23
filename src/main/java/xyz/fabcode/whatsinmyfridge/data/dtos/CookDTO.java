package xyz.fabcode.whatsinmyfridge.data.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
public class CookDTO {
    private UUID uuid;
    private Collection<IngredientDTO> ingredients;
    private LocalDateTime time;
    private RecipeDTO recipeDTO;
}
