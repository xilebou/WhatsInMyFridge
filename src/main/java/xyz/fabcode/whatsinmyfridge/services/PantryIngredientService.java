package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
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
    private final IngredientService ingredientService;

    public PantryIngredientService(PantryIngredientRepository pantryIngredientRepository, PantryService pantryService, IngredientMapper mapper, IngredientService ingredientService) {
        this.pantryIngredientRepository = pantryIngredientRepository;
        this.pantryService = pantryService;
        this.mapper = mapper;
        this.ingredientService = ingredientService;
    }

    /**
     * Adds a pantry ingredient to the database
     * If ingredient already present, update it
     * If Pantry ingredient has no generic, create one, else link it from generic Uuid
     * @param ingredientDTO ingredient to save
     */
    public void addPantryIngredient(IngredientDTO ingredientDTO) {
        PantryIngredient createdIngredientEntity = mapper.mapToEntity(ingredientDTO);
        if (createdIngredientEntity.getUuid() == null) createdIngredientEntity.setUuid(UUID.randomUUID());

        if (ingredientDTO.getGenericUuid() == null) {
            Ingredient generic = createdIngredientEntity.getGeneric();
            ingredientService.addIngredient(generic); // create new generic because it doesn't exist yet
        } else {
            Ingredient generic = ingredientService.getIngredientWithUuid(ingredientDTO.getGenericUuid());
            if (generic == null) throw new RuntimeException("Generic ingredient with this uuid could not be found");
            createdIngredientEntity.setGeneric(generic);
        }

        if (pantryIngredientRepository.countAllByExpirationDateAndBarcode(ingredientDTO.getExpiryDate(),
                ingredientDTO.getBarcode()) != 0){ // if item already exists with same expiration date
            PantryIngredient exisistingPantryIngredient = pantryIngredientRepository.findFirstByBarcodeAndExpirationDate(createdIngredientEntity.getBarcode(), createdIngredientEntity.getExpirationDate());
            exisistingPantryIngredient.setQuantity(exisistingPantryIngredient.getQuantity() + createdIngredientEntity.getQuantity());
            pantryIngredientRepository.save(exisistingPantryIngredient);
        } else if (pantryIngredientRepository.countAllByBarcodeOrUuid(ingredientDTO.getBarcode(),
                ingredientDTO.getUuid()) == 0) { // if new item
            pantryIngredientRepository.save(createdIngredientEntity);
        }  else {
            pantryIngredientRepository.save(createdIngredientEntity);
        }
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
