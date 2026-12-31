package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientInformationDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

import java.util.LinkedHashMap;
import java.util.UUID;

@Component
public class IngredientMapper {
    public PantryIngredient mapToEntity(IngredientDTO ingredientDTO) {
        Ingredient generic = new Ingredient();
        generic.setDescription(ingredientDTO.getDescription());
        generic.setName(ingredientDTO.getName());
        try {
            generic.setUnit(Ingredient.QuantityUnit.valueOf(ingredientDTO.getUnit()));
        } catch (IllegalArgumentException e) {
            generic.setUnit(Ingredient.QuantityUnit.UNIT);
        }
        generic.setDefaultServing(ingredientDTO.getDefaultServing());
        generic.setUuid(ingredientDTO.getGenericUuid());

        PantryIngredient pantryIngredient = new PantryIngredient();
        pantryIngredient.setBarcode(ingredientDTO.getBarcode());
        pantryIngredient.setExpirationDate(ingredientDTO.getExpiryDate());
        pantryIngredient.setGeneric(generic);
        pantryIngredient.setQuantity(ingredientDTO.getQuantity());
        pantryIngredient.setName(ingredientDTO.getName());
        pantryIngredient.setImageURL(ingredientDTO.getImageURL());
        pantryIngredient.setUuid(ingredientDTO.getUuid() != null && !ingredientDTO.getUuid().isBlank() ? UUID.fromString(ingredientDTO.getUuid()): UUID.randomUUID());
        return pantryIngredient;
    }
    
    public IngredientDTO mapToDto(PantryIngredient pantryIngredient) {
        if (pantryIngredient == null) return null;

        return IngredientDTO.builder()
                .uuid(String.valueOf(pantryIngredient.getUuid()))
                .barcode(pantryIngredient.getBarcode())
                .name(pantryIngredient.getName() != null ? pantryIngredient.getName(): pantryIngredient.getGeneric().getName())
                .description(pantryIngredient.getGeneric().getDescription())
                .quantity(pantryIngredient.getQuantity())
                .unit(pantryIngredient.getGeneric().getUnit().toString())
                .expiryDate(pantryIngredient.getExpirationDate())
                .genericUuid(pantryIngredient.getGeneric() != null ? pantryIngredient.getGeneric().getUuid(): null)
                .imageURL(pantryIngredient.getImageURL())
                .defaultServing(pantryIngredient.getGeneric() != null ? pantryIngredient.getGeneric().getDefaultServing() : 1)
                .build();
    }

    public IngredientDTO mapToDto(Ingredient ingredient) {
        return IngredientDTO.builder()
                .uuid(String.valueOf(ingredient.getUuid()))
                .barcode(null)
                .name(ingredient.getName())
                .description(ingredient.getDescription())
                .quantity(0)
                .unit(ingredient.getUnit().toString())
                .expiryDate(null)
                .genericUuid(ingredient.getUuid())
                .imageURL(null)
                .defaultServing(ingredient.getDefaultServing())
                .build();
    }

    public IngredientDTO mapToDto(IngredientInformationDTO ingredient) {
        return mapToDto(mapToEntity(ingredient));
    }

    public PantryIngredient mapToEntity(IngredientInformationDTO ingredient) {
        Ingredient generic = new Ingredient();

        if (ingredient.getProductValue("categories") != null) generic.setDescription(ingredient.getProductValue("categories"));
        else generic.setDescription(ingredient.getCategories());
        if (ingredient.getProductValue("generic_name") != null && !ingredient.getProductValue("generic_name").isEmpty()) generic.setName(ingredient.getProductValue("generic_name"));
        else if (ingredient.getProductValue("name") != null && !ingredient.getProductValue("name").isEmpty()) generic.setName(ingredient.getProductValue("name"));
        else generic.setName(ingredient.getCode());
        try {
            generic.setUnit(Ingredient.QuantityUnit
                    .valueOf(ingredient.getProductValue("serving_quantity_unit").toUpperCase()));
        } catch (IllegalArgumentException e) {
            generic.setUnit(Ingredient.QuantityUnit.UNIT);
        }
        generic.setDefaultServing(Double.parseDouble(ingredient.getProductValue("serving_quantity")));
        generic.setUuid(UUID.randomUUID());

        PantryIngredient pantryIngredient = new PantryIngredient();
        pantryIngredient.setBarcode(ingredient.getCode());
        pantryIngredient.setExpirationDate(null);
        pantryIngredient.setGeneric(generic);
        pantryIngredient.setQuantity(0.0);
        pantryIngredient.setName(ingredient.getProductName());
        pantryIngredient.setImageURL(ingredient.getImageUrl());
        pantryIngredient.setUuid(UUID.randomUUID());
        return pantryIngredient;
    }
}
