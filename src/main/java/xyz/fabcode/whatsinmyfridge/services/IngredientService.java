package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;

@Service
public class IngredientService {
    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }
}
