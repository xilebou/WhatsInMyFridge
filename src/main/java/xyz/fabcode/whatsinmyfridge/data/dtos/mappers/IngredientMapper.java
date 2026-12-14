package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.springframework.stereotype.Component;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

import java.util.UUID;

@Component
public class IngredientMapper {
    public PantryIngredient mapToEntity(IngredientDTO ingredientDTO) {
        Ingredient generic = new Ingredient();
        generic.setDescription(ingredientDTO.getDescription());
        generic.setName(ingredientDTO.getName());
        generic.setUnit(Ingredient.QuantityUnit.valueOf(ingredientDTO.getUnit()));
        generic.setUuid(ingredientDTO.getGenericUuid());

        PantryIngredient pantryIngredient = new PantryIngredient();
        pantryIngredient.setBarcode(ingredientDTO.getBarcode());
        pantryIngredient.setExpirationDate(ingredientDTO.getExpiryDate());
        pantryIngredient.setGeneric(generic);
        pantryIngredient.setQuantity(ingredientDTO.getQuantity());
        pantryIngredient.setName(ingredientDTO.getName());
        pantryIngredient.setImageURL(ingredientDTO.getImageURL());
        return pantryIngredient;
    }
    
    public IngredientDTO mapToDto(PantryIngredient pantryIngredient) {
        if (pantryIngredient == null) return null;

        return IngredientDTO.builder()
                .uuid(String.valueOf(pantryIngredient.getUuid()))
                .barcode(pantryIngredient.getBarcode())
                .description(pantryIngredient.getGeneric().getDescription())
                .quantity(pantryIngredient.getQuantity())
                .unit(pantryIngredient.getGeneric().getUnit().toString())
                .expiryDate(pantryIngredient.getExpirationDate())
                .imageURL(pantryIngredient.getImageURL())
                .build();
    }
}
