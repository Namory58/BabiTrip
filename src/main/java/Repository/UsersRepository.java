package Repository;
import Entity.User;
import org.springframework.stereotype.Repository; // <-- AJOUTE CETTE LIGNE
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


@Repository
public interface UsersRepository extends JpaRepository<User, UUID> {

    User findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}
