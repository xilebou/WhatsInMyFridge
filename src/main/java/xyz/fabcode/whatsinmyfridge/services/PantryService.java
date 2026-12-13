package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.stereotype.Service;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;
import xyz.fabcode.whatsinmyfridge.data.repositories.PantryRepository;

import java.util.UUID;

@Service
public class PantryService {
    private final PantryRepository pantryRepository;

    public PantryService(PantryRepository pantryRepository) {
        this.pantryRepository = pantryRepository;
    }

    protected Pantry getPantryEntityWithUuid(UUID uuid) {
        return pantryRepository.findFirstByUuid(uuid);
    }
}
