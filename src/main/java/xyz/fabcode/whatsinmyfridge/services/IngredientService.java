package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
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

    public boolean addIngredient(Ingredient generic) {
        if (generic.getUuid() == null) generic.setUuid(UUID.randomUUID());

        // if there is a generic ingredient with the same uuid that matches
        if (ingredientRepository.countAllByUuid(generic.getUuid()) != 0) {
            Ingredient matchingGeneric = ingredientRepository.findFirstByUuid(generic.getUuid());
            generic.setId(matchingGeneric.getId());
            return false;
        }
        // if there is a generic ingredient with the same name that matches
        else if (ingredientRepository.countAllByName(generic.getName()) != 0) {
            Ingredient matchingGeneric = ingredientRepository.findFirstByName(generic.getName());
            generic.setId(matchingGeneric.getId());
            return false;
        }

        else {
            ingredientRepository.save(generic);
        }

        return true;
    }

    public Ingredient getIngredientWithUuid(UUID genericUuid) {
        return ingredientRepository.findFirstByUuid(genericUuid);
    }
}
