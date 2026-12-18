package jwt.basic.impl.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jwt.basic.impl.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // used by login and by the JWT filter / UserDetailsService
    Optional<User> findByEmail(String email);

    // used by registration to return 409 on a duplicate email
    boolean existsByEmail(String email);
}