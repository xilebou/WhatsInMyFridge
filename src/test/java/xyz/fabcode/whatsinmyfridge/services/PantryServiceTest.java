package xyz.fabcode.whatsinmyfridge.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryRepository;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PantryServiceTest {

    @Mock
    private PantryRepository pantryRepository;

    @InjectMocks
    private PantryService pantryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getPantryEntityWithUuid() {
        UUID uuid = UUID.randomUUID();
        Pantry pantry = new Pantry();
        pantry.setUuid(uuid);

        when(pantryRepository.findFirstByUuid(uuid)).thenReturn(pantry);

        Pantry result = pantryService.getPantryEntityWithUuid(uuid);

        assertNotNull(result);
        assertEquals(uuid, result.getUuid());
        verify(pantryRepository, times(1)).findFirstByUuid(uuid);
    }
}
