package com.delivery.confirmation.repository;

import com.delivery.confirmation.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // This allows us to find a user by typing their email
    Optional<User> findByEmail(String email);
}