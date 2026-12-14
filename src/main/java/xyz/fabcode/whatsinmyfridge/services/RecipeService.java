package xyz.fabcode.whatsinmyfridge.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xyz.fabcode.whatsinmyfridge.data.dtos.RecipeDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.RecipeMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Recipe;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;
import xyz.fabcode.whatsinmyfridge.data.repositories.RecipeRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;
    private final RecipeMapper recipeMapper;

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
        List<Ingredient> ingredients = resolveIngredients(recipeDTO.getIngredients());
        Recipe recipe = recipeMapper.mapToEntity(recipeDTO, ingredients);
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
        List<Ingredient> ingredients = resolveIngredients(recipeDTO.getIngredients());
        Recipe updated = recipeMapper.mapToEntity(recipeDTO, ingredients);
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

    private List<Ingredient> resolveIngredients(Collection<String> ingredientNames) {
        if (ingredientNames == null) {
            return List.of();
        }
        return ingredientNames.stream()
                .map(name -> ingredientRepository.findAll().stream()
                        .filter(i -> i.getName().equalsIgnoreCase(name))
                        .findFirst()
                        .orElseGet(() -> {
                            Ingredient newIng = new Ingredient();
                            newIng.setName(name);
                            return ingredientRepository.save(newIng);
                        }))
                .collect(Collectors.toList());
    }
}
