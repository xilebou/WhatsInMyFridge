package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PantryRepositoryTest {

    @Autowired
    private PantryRepository pantryRepository;

    @Test
    void testSaveAndFindFirstByUuid() {
        UUID uuid = UUID.randomUUID();
        Pantry pantry = new Pantry();
        pantry.setUuid(uuid);

        pantryRepository.save(pantry);

        Pantry found = pantryRepository.findFirstByUuid(uuid);
        assertNotNull(found);
        assertEquals(uuid, found.getUuid());
    }
}
