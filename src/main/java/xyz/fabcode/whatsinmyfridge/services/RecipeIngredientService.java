package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecipeIngredientService {

    private final IngredientService ingredientService;
    private final IngredientMapper ingredientMapper;

    public RecipeIngredientService(IngredientService ingredientService, IngredientMapper ingredientMapper) {
        this.ingredientService = ingredientService;
        this.ingredientMapper = ingredientMapper;
    }

    public List<RecipeIngredient> resolveRecipeIngredients(Collection<IngredientDTO> ingredientDTOs) {
        if (ingredientDTOs == null) {
            return List.of();
        }
        return ingredientDTOs.stream().map(dto -> {
            Ingredient ingredient = null;
            if (dto.getUuid() != null && !dto.getUuid().isBlank()) {
                try {
                    ingredient = ingredientService.getIngredientWithUuid(UUID.fromString(dto.getUuid()));
                } catch (IllegalArgumentException e) {
                    // ignore invalid uuid
                }
            }
            if (ingredient == null && dto.getGenericUuid() != null) {
                ingredient = ingredientService.getIngredientWithUuid(dto.getGenericUuid());
            }
            if (ingredient == null && dto.getName() != null) {
                ingredient = ingredientService.getIngredientWithName(dto.getName());
            }
            if (ingredient == null && dto.getName() != null) {
                ingredient = ingredientMapper.mapToEntity(dto).getGeneric();
                ingredientService.addIngredient(ingredient);
            }

            RecipeIngredient ri = new RecipeIngredient();
            ri.setIngredient(ingredient);
            ri.setQuantityRequired(dto.getQuantity() > 0 ? dto.getQuantity() : 1.0);
            return ri;
        }).collect(Collectors.toList());
    }
}
