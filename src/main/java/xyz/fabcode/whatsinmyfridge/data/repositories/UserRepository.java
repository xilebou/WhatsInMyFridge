package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import xyz.fabcode.whatsinmyfridge.data.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findFirstByUsername(String username);
}
