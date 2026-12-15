package xyz.fabcode.whatsinmyfridge.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.RecipeMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;
import xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.RecipeRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final RecipeMapper recipeMapper;
    private final RecipeIngredientService recipeIngredientService;

    public RecipeService(RecipeRepository recipeRepository, RecipeMapper recipeMapper, RecipeIngredientService recipeIngredientService) {
        this.recipeRepository = recipeRepository;
        this.recipeMapper = recipeMapper;
        this.recipeIngredientService = recipeIngredientService;
    }

    public Collection<RecipeDTO> getAllRecipes() {
        return recipeRepository.findAll().stream()
                .map(recipeMapper::mapToDto)
                .collect(Collectors.toList());
    }

    public RecipeDTO getRecipeByUuid(UUID uuid) {
        Recipe recipe = recipeRepository.findFirstByUuid(uuid);
        return recipe != null ? recipeMapper.mapToDto(recipe) : null;
    }

    @Transactional
    public RecipeDTO createRecipe(RecipeDTO recipeDTO) {
        if (recipeDTO.getUuid() == null) {
            recipeDTO.setUuid(UUID.randomUUID());
        }
        List<RecipeIngredient> recipeIngredients = recipeIngredientService.resolveRecipeIngredients(recipeDTO.getIngredients());
        Recipe recipe = recipeMapper.mapToEntity(recipeDTO, recipeIngredients);
        Recipe saved = recipeRepository.save(recipe);
        return recipeMapper.mapToDto(saved);
    }

    @Transactional
    public RecipeDTO updateRecipe(UUID uuid, RecipeDTO recipeDTO) {
        Recipe existing = recipeRepository.findFirstByUuid(uuid);
        if (existing == null) {
            return null;
        }
        recipeDTO.setUuid(uuid);
        List<RecipeIngredient> recipeIngredients = recipeIngredientService.resolveRecipeIngredients(recipeDTO.getIngredients());
        Recipe updated = recipeMapper.mapToEntity(recipeDTO, recipeIngredients);
        updated.setId(existing.getId());
        Recipe saved = recipeRepository.save(updated);
        return recipeMapper.mapToDto(saved);
    }

    @Transactional
    public void deleteRecipe(UUID uuid) {
        Recipe existing = recipeRepository.findFirstByUuid(uuid);
        if (existing != null) {
            recipeRepository.delete(existing);
        }
    }

    public Collection<RecipeDTO> getRecipesThatContainIngredients(List<UUID> ingredientUuids) {
        // todo optimize by making a better sql request
        return recipeRepository.findAll().stream()
                .filter(r -> r.getIngredients().stream()
                        .map(i -> i.getIngredient().getUuid())
                        .anyMatch(ingredientUuids::contains))
                .map(recipeMapper::mapToDto)
                .toList();
    }

}
