package com.kirubel.rental.rental_system.repository;

import com.kirubel.rental.rental_system.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    // This allows you to find users by their Keycloak ID later
    Optional<UserEntity> findByKeycloakId(String keycloakId);
}