package xyz.fabcode.whatsinmyfridge.data.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import xyz.fabcode.whatsinmyfridge.data.entities.User;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveAndFind() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");

        User saved = userRepository.save(user);
        assertNotNull(saved.getId());

        User found = userRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("testuser", found.getUsername());
    }
}
