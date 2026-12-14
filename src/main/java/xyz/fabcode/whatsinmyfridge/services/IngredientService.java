package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class IngredientService {
    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    public List<Ingredient> resolveIngredients(Collection<String> ingredientNames) {
        if (ingredientNames == null) {
            return List.of();
        }
        return ingredientNames.stream()
                .map(ingredientRepository::findFirstByName)
                .collect(Collectors.toList());
    }
}
