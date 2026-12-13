package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryIngredientRepository;

import java.util.Collection;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PantryIngredientService {
    private final PantryIngredientRepository pantryIngredientRepository;
    private final PantryService pantryService;
    private final IngredientMapper mapper;

    public PantryIngredientService(PantryIngredientRepository pantryIngredientRepository, PantryService pantryService, IngredientMapper mapper) {
        this.pantryIngredientRepository = pantryIngredientRepository;
        this.pantryService = pantryService;
        this.mapper = mapper;
    }

    public void addPantryIngredient(IngredientDTO ingredientDTO) {
        pantryIngredientRepository.save(mapper.mapToEntity(ingredientDTO));
    }

    public void removePantryIngredientWithUuid(UUID uuid) {
        pantryIngredientRepository.deleteAllByUuid(uuid);
    }

    public void updatePantryIngredient(IngredientDTO ingredientDTO, UUID pantryUuid) {
        PantryIngredient ingredient = getIngredientEntityWithUuid(UUID.fromString(ingredientDTO.getUuid()));
        ingredient.setName(ingredientDTO.getName());
        ingredient.setQuantity(ingredientDTO.getQuantity());
        ingredient.setExpirationDate(ingredientDTO.getExpiryDate());
        ingredient.setBarcode(ingredientDTO.getBarcode());
        ingredient.setPantry(pantryService.getPantryEntityWithUuid(pantryUuid));

        pantryIngredientRepository.save(ingredient);
    }

    public Collection<IngredientDTO> getAllIngredients() {
        return pantryIngredientRepository.findAll().stream()
                .map(mapper::mapToDto)
                .toList();
    }

    public IngredientDTO getIngredientWithUuid(UUID uuid) {
        return mapper.mapToDto(getIngredientEntityWithUuid(uuid));
    }

    protected PantryIngredient getIngredientEntityWithUuid(UUID uuid) {
        return pantryIngredientRepository.findAllByUuid(uuid);
    }
}
