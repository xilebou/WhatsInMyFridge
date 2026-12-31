package xyz.fabcode.whatsinmyfridge.services;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryIngredientRepository;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Function;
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
    @Transactional
    public void addPantryIngredient(IngredientDTO ingredientDTO) {
        PantryIngredient createdIngredientEntity = mapper.mapToEntity(ingredientDTO);
        if (createdIngredientEntity.getUuid() == null) createdIngredientEntity.setUuid(UUID.randomUUID());

        if (ingredientDTO.getGenericUuid() == null) {
            Ingredient generic;
            try {
                generic = ingredientService.createIngredientFromBarcode(ingredientDTO.getBarcode()); // create new generic from off;
                if (generic == null) {
                    generic = createdIngredientEntity.getGeneric();
                    ingredientService.addIngredient(generic);
                } else {
                    generic.setName(ingredientDTO.getName());
                }
            } catch (HttpClientErrorException.NotFound e) {
                generic = createdIngredientEntity.getGeneric();
                ingredientService.addIngredient(generic);
            }
            applyDefaultServingForNewGeneric(createdIngredientEntity, ingredientDTO, generic);
            createdIngredientEntity.setGeneric(generic);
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
        } else {
            pantryIngredientRepository.save(createdIngredientEntity);
        }
    }

    /**
     * The frontend cannot multiply by the default serving when the generic ingredient is
     * created from the barcode, so the backend applies it when the user entered a plain count.
     */
    private void applyDefaultServingForNewGeneric(PantryIngredient pantryIngredient, IngredientDTO ingredientDTO, Ingredient generic) {
        if (generic.getUnit() == null || generic.getUnit() == Ingredient.QuantityUnit.UNIT) return;
        String unit = ingredientDTO.getUnit();
        if (unit != null && !unit.isBlank() && !unit.trim().equalsIgnoreCase("UNIT")) return;
        double serving = generic.getDefaultServing() > 0 ? generic.getDefaultServing() : 1;
        pantryIngredient.setQuantity(pantryIngredient.getQuantity() * serving);
    }

    @Transactional
    public void removePantryIngredientWithUuid(UUID uuid) {
        pantryIngredientRepository.deleteAllByUuid(uuid);
    }

    @Transactional
    public void updatePantryIngredient(IngredientDTO ingredientDTO) {
        PantryIngredient ingredient = getIngredientEntityWithUuid(UUID.fromString(ingredientDTO.getUuid()));

        if (ingredient == null) {
            addPantryIngredient(ingredientDTO);
            return;
        }

        ingredient.setName(ingredientDTO.getName());
        ingredient.setQuantity(ingredientDTO.getQuantity());
        ingredient.setExpirationDate(ingredientDTO.getExpiryDate());
        ingredient.setBarcode(ingredientDTO.getBarcode());

        pantryIngredientRepository.save(ingredient);
    }

    @Transactional
    public void updatePantryIngredient(UUID ingredientUUID, Function<IngredientDTO, IngredientDTO> updater) {
        IngredientDTO ingredient = getIngredientWithUuid(ingredientUUID);
        IngredientDTO updatedIngredient = updater.apply(ingredient);

        updatePantryIngredient(updatedIngredient);
    }

    @Transactional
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

    public IngredientDTO getIngredientFromGenericUuid(UUID uuid) {
        return mapper.mapToDto(pantryIngredientRepository.findAllByGeneric_Uuid(uuid));
    }

    public void addPantryIngredients(Collection<IngredientDTO> ingredientDTO) {
        ingredientDTO.forEach(this::addPantryIngredient);
    }
}
