package dev.godoi.libris.adapters.out.persistence.repository;

import dev.godoi.libris.application.port.out.persistence.UserRepository;
import dev.godoi.libris.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<User, Long>, UserRepository {

    @Override
    Optional<User> findByEmail(String email);

    @Override
    boolean existsByEmail(String email);

    @Override
    boolean existsByCpf(String cpf);
}