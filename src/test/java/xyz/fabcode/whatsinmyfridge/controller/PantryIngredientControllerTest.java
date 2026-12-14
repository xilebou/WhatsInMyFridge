package xyz.fabcode.whatsinmyfridge.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.services.PantryIngredientService;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PantryIngredientControllerTest {

    @Mock
    private PantryIngredientService pantryIngredientService;

    @InjectMocks
    private PantryIngredientController pantryIngredientController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllPantryIngredients() {
        when(pantryIngredientService.getAllIngredients()).thenReturn(Collections.emptyList());

        ResponseEntity<Collection<IngredientDTO>> response = pantryIngredientController.getAllPantryIngredients();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void getPantryIngredientByUuid() {
        UUID uuid = UUID.randomUUID();
        IngredientDTO dto = IngredientDTO.builder()
                .uuid(uuid.toString())
                .name("Milk")
                .quantity(1.0)
                .unit("LITER")
                .expiryDate(LocalDate.now().plusDays(5))
                .build();

        when(pantryIngredientService.getIngredientWithUuid(uuid)).thenReturn(dto);

        ResponseEntity<IngredientDTO> response = pantryIngredientController.getPantryIngredientByUuid(uuid);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
    }

    @Test
    void getPantryIngredientByUuidNotFound() {
        UUID uuid = UUID.randomUUID();
        when(pantryIngredientService.getIngredientWithUuid(uuid)).thenReturn(null);

        ResponseEntity<IngredientDTO> response = pantryIngredientController.getPantryIngredientByUuid(uuid);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void createPantryIngredient() {
        IngredientDTO dto = IngredientDTO.builder()
                .name("Milk")
                .quantity(1.0)
                .unit("LITER")
                .expiryDate(LocalDate.now().plusDays(5))
                .build();

        doNothing().when(pantryIngredientService).addPantryIngredient(any(IngredientDTO.class));

        ResponseEntity<Void> response = pantryIngredientController.createPantryIngredient(dto);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        verify(pantryIngredientService, times(1)).addPantryIngredient(dto);
    }

    @Test
    void updatePantryIngredient() {
        UUID uuid = UUID.randomUUID();
        IngredientDTO dto = IngredientDTO.builder()
                .uuid(uuid.toString())
                .pantryUuid(uuid)
                .name("Milk")
                .quantity(2.0)
                .unit("LITER")
                .expiryDate(LocalDate.now().plusDays(5))
                .build();

        doNothing().when(pantryIngredientService).updatePantryIngredient(any(IngredientDTO.class), any(UUID.class));

        ResponseEntity<Void> response = pantryIngredientController.updatePantryIngredient(uuid, dto);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(pantryIngredientService, times(1)).updatePantryIngredient(eq(dto), eq(uuid));
    }

    @Test
    void deletePantryIngredient() {
        UUID uuid = UUID.randomUUID();
        doNothing().when(pantryIngredientService).removePantryIngredientWithUuid(uuid);

        ResponseEntity<Void> response = pantryIngredientController.deletePantryIngredient(uuid);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(pantryIngredientService, times(1)).removePantryIngredientWithUuid(uuid);
    }
}
