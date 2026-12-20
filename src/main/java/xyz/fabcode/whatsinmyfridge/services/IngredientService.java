package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.RecipeIngredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.IngredientRepository;
import xyz.fabcode.whatsinmyfridge.services.exceptions.ApiLimitException;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class IngredientService {
    private final IngredientRepository ingredientRepository;
    private final IngredientMapper ingredientMapper;
    private final BarcodeResolverService barcodeResolverService;

    public IngredientService(IngredientRepository ingredientRepository, IngredientMapper ingredientMapper, BarcodeResolverService barcodeResolverService) {
        this.ingredientRepository = ingredientRepository;
        this.ingredientMapper = ingredientMapper;
        this.barcodeResolverService = barcodeResolverService;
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

    public Ingredient createIngredientFromBarcode(String barcode) {
        try {
            IngredientDTO ingredientDTO = barcodeResolverService.resolveBarcode(barcode);
            if (ingredientDTO == null) return null;
            Ingredient ingredient = ingredientMapper.mapToEntity(ingredientDTO).getGeneric();
            ingredientRepository.save(ingredient);
            return ingredient;
        } catch (ApiLimitException e) {
            throw new RuntimeException(e);
        }
    }

    public Ingredient getIngredientWithUuid(UUID genericUuid) {
        return ingredientRepository.findFirstByUuid(genericUuid);
    }

    public Ingredient getIngredientWithName(String name) {
        return ingredientRepository.findFirstByName(name);
    }

    public Collection<IngredientDTO> getAllIngredients() {
        return ingredientRepository.findAll().stream()
                .map(ingredientMapper::mapToDto)
                .toList();
    }
}
