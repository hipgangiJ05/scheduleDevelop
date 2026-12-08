package org.example.scheduledevelop.user.repository;

import jakarta.validation.constraints.NotBlank;
import org.example.scheduledevelop.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Long id(Long id);

    Optional<User> findByEmail(@NotBlank String email);
}
