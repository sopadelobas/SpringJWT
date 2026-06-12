package br.dev.smds.SpringJWT.repositories;

import br.dev.smds.SpringJWT.entities.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}
