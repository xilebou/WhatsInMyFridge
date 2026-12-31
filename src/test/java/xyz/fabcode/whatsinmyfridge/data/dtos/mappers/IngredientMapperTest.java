package xyz.fabcode.whatsinmyfridge.data.dtos.mappers;

import org.junit.jupiter.api.Test;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredientMapperTest {

    private final IngredientMapper mapper = new IngredientMapper();

    @Test
    void mapGenericToDtoExposesUnitAndDefaultServing() {
        Ingredient generic = new Ingredient();
        generic.setUuid(UUID.randomUUID());
        generic.setName("Cereal");
        generic.setUnit(Ingredient.QuantityUnit.G);
        generic.setDefaultServing(250);

        IngredientDTO dto = mapper.mapToDto(generic);

        assertEquals("G", dto.getUnit());
        assertEquals(250, dto.getDefaultServing());
    }

    @Test
    void mapPantryIngredientToDtoExposesGenericDefaultServing() {
        Ingredient generic = new Ingredient();
        generic.setUuid(UUID.randomUUID());
        generic.setName("Cereal");
        generic.setUnit(Ingredient.QuantityUnit.G);
        generic.setDefaultServing(250);

        PantryIngredient pantryIngredient = new PantryIngredient();
        pantryIngredient.setUuid(UUID.randomUUID());
        pantryIngredient.setQuantity(500.0);
        pantryIngredient.setGeneric(generic);

        IngredientDTO dto = mapper.mapToDto(pantryIngredient);

        assertEquals("G", dto.getUnit());
        assertEquals(500.0, dto.getQuantity());
        assertEquals(250, dto.getDefaultServing());
    }

    @Test
    void mapDtoToEntityDefaultsServingToOne() {
        IngredientDTO dto = IngredientDTO.builder()
                .uuid(UUID.randomUUID().toString())
                .name("Cereal")
                .unit("G")
                .quantity(2)
                .build();

        PantryIngredient entity = mapper.mapToEntity(dto);

        assertEquals(1, entity.getGeneric().getDefaultServing());
    }
}
