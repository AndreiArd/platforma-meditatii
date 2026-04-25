package ro.andrei.platformameditatii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.andrei.platformameditatii.model.User;
import java.util.List;

// interface for database operations related to the user entity
public interface UserRepository extends JpaRepository<User, Long> {

    // retrieves a user record based on the unique username attribute
    User findByUsername(String username);

    // retrieves a list of users that share a specific security role
    List<User> findByRole(String role);
}