
import com.wallet.entity.User;
import com.wallet.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class UserServiceTest {
    @Autowired
    private UserRepository repo;

    @Test
    void testCreateUser() {
        User user = new User();
        user.setUsername("test");
        user.setPassword("123");
        User saved = repo.save(user);
        assertNotNull(saved.getId());
    }

    @Test
    void testFindUser() {
        User user = new User();
        user.setUsername("abc");
        user.setPassword("123");
        repo.save(user);
        Optional<User> found = repo.findByUsername("abc");
        assertTrue(found.isPresent());
    }
}