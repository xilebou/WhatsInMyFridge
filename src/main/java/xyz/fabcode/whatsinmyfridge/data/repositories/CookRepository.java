package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.Cook;

public interface CookRepository extends JpaRepository<Cook, Long> {
}
