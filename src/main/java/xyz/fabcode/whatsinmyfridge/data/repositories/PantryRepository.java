package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.Pantry;

import java.util.UUID;

public interface PantryRepository extends JpaRepository<Pantry, Long> {
    Pantry findFirstByUuid(UUID uuid);
}
