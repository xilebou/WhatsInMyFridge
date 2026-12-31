package xyz.fabcode.whatsinmyfridge.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.data.entities.Ingredient;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;
import xyz.fabcode.whatsinmyfridge.data.entities.PantryIngredient;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryIngredientRepository;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PantryIngredientServiceTest {

    @Mock
    private IngredientService ingredientService;

    @Mock
    private PantryIngredientRepository pantryIngredientRepository;

    @Mock
    private PantryService pantryService;

    @Mock
    private IngredientMapper mapper;

    @InjectMocks
    private PantryIngredientService pantryIngredientService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addPantryIngredient() {
        IngredientDTO dto = IngredientDTO.builder()
                .name("Milk")
                .quantity(1.0)
                .unit("LITER")
                .expiryDate(LocalDate.now().plusDays(5))
                .build();

        PantryIngredient entity = new PantryIngredient();
        entity.setGeneric(new Ingredient());
        when(mapper.mapToEntity(dto)).thenReturn(entity);
        when(pantryIngredientRepository.save(entity)).thenReturn(entity);

        pantryIngredientService.addPantryIngredient(dto);

        verify(mapper, times(1)).mapToEntity(dto);
        verify(pantryIngredientRepository, times(1)).save(entity);
    }

    @Test
    void removePantryIngredientWithUuid() {
        UUID uuid = UUID.randomUUID();
        doNothing().when(pantryIngredientRepository).deleteAllByUuid(uuid);

        pantryIngredientService.removePantryIngredientWithUuid(uuid);

        verify(pantryIngredientRepository, times(1)).deleteAllByUuid(uuid);
    }

    @Test
    void updatePantryIngredient() {
        UUID uuid = UUID.randomUUID();
        IngredientDTO dto = IngredientDTO.builder()
                .uuid(uuid.toString())
                .name("Organic Milk")
                .quantity(2.0)
                .unit("LITER")
                .expiryDate(LocalDate.now().plusDays(10))
                .barcode("12345")
                .build();

        PantryIngredient existingIngredient = new PantryIngredient();
        existingIngredient.setUuid(uuid);

        when(pantryIngredientRepository.findAllByUuid(uuid)).thenReturn(existingIngredient);
        when(pantryIngredientRepository.save(existingIngredient)).thenReturn(existingIngredient);

        pantryIngredientService.updatePantryIngredient(dto);

        assertEquals("Organic Milk", existingIngredient.getName());
        assertEquals(2.0, existingIngredient.getQuantity());
        assertEquals(dto.getExpiryDate(), existingIngredient.getExpirationDate());
        assertEquals("12345", existingIngredient.getBarcode());
        verify(pantryIngredientRepository, times(1)).save(existingIngredient);
    }

    @Test
    void updatePantryIngredientWithCallback() {
        UUID uuid = UUID.randomUUID();
        IngredientDTO dto = IngredientDTO.builder()
                .uuid(uuid.toString())
                .name("Organic Milk")
                .quantity(2.0)
                .unit("LITER")
                .expiryDate(LocalDate.now().plusDays(10))
                .barcode("12345")
                .build();

        PantryIngredient existingIngredient = new PantryIngredient();
        existingIngredient.setUuid(uuid);

        when(pantryIngredientRepository.findAllByUuid(uuid)).thenReturn(existingIngredient);
        when(pantryIngredientRepository.save(existingIngredient)).thenReturn(existingIngredient);
        when(mapper.mapToDto(existingIngredient)).thenReturn(dto);

        pantryIngredientService.updatePantryIngredient(UUID.fromString(dto.getUuid()), (i) -> {
            i.setQuantity(Double.MAX_VALUE);
            return i;
        });

        assertEquals("Organic Milk", existingIngredient.getName());
        assertEquals(Double.MAX_VALUE, existingIngredient.getQuantity());
        assertEquals(dto.getExpiryDate(), existingIngredient.getExpirationDate());
        assertEquals("12345", existingIngredient.getBarcode());
        verify(pantryIngredientRepository, times(1)).save(existingIngredient);
    }

    @Test
    void getAllIngredients() {
        PantryIngredient pi1 = new PantryIngredient();
        PantryIngredient pi2 = new PantryIngredient();
        List<PantryIngredient> entities = Arrays.asList(pi1, pi2);

        IngredientDTO dto1 = IngredientDTO.builder().name("Milk").build();
        IngredientDTO dto2 = IngredientDTO.builder().name("Cheese").build();

        when(pantryIngredientRepository.findAll()).thenReturn(entities);
        when(mapper.mapToDto(pi1)).thenReturn(dto1);
        when(mapper.mapToDto(pi2)).thenReturn(dto2);

        Collection<IngredientDTO> result = pantryIngredientService.getAllIngredients();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void getIngredientWithUuid() {
        UUID uuid = UUID.randomUUID();
        PantryIngredient pi = new PantryIngredient();
        pi.setUuid(uuid);

        IngredientDTO dto = IngredientDTO.builder()
                .uuid(uuid.toString())
                .name("Milk")
                .build();

        when(pantryIngredientRepository.findAllByUuid(uuid)).thenReturn(pi);
        when(mapper.mapToDto(pi)).thenReturn(dto);

        IngredientDTO result = pantryIngredientService.getIngredientWithUuid(uuid);

        assertNotNull(result);
        assertEquals(dto, result);
    }

    @Test
    void addPantryIngredientMultipliesByDefaultServingForNewGeneric() {
        IngredientDTO dto = IngredientDTO.builder()
                .barcode("123")
                .name("Cereal")
                .quantity(2.0)
                .unit("UNIT")
                .build();

        PantryIngredient entity = new PantryIngredient();
        entity.setQuantity(2.0);
        Ingredient generic = new Ingredient();
        generic.setUnit(Ingredient.QuantityUnit.G);
        generic.setDefaultServing(250);

        when(mapper.mapToEntity(dto)).thenReturn(entity);
        when(ingredientService.createIngredientFromBarcode("123")).thenReturn(generic);
        when(pantryIngredientRepository.save(entity)).thenReturn(entity);

        pantryIngredientService.addPantryIngredient(dto);

        assertEquals(500.0, entity.getQuantity());
        assertEquals(generic, entity.getGeneric());
    }

    @Test
    void addPantryIngredientDoesNotMultiplyWhenUnitIsGivenInGenericUnit() {
        IngredientDTO dto = IngredientDTO.builder()
                .barcode("123")
                .name("Cereal")
                .quantity(333.0)
                .unit("G")
                .build();

        PantryIngredient entity = new PantryIngredient();
        entity.setQuantity(333.0);
        Ingredient generic = new Ingredient();
        generic.setUnit(Ingredient.QuantityUnit.G);
        generic.setDefaultServing(250);

        when(mapper.mapToEntity(dto)).thenReturn(entity);
        when(ingredientService.createIngredientFromBarcode("123")).thenReturn(generic);
        when(pantryIngredientRepository.save(entity)).thenReturn(entity);

        pantryIngredientService.addPantryIngredient(dto);

        assertEquals(333.0, entity.getQuantity());
    }
}
