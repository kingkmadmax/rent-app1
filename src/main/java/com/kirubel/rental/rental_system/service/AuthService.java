package com.kirubel.rental.rental_system.service;

import com.kirubel.rental.rental_system.model.UserEntity;
import com.kirubel.rental.rental_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    @Async
    public void syncUser(Jwt jwt) {

        String keycloakId = jwt.getSubject();

        Optional<UserEntity> existing = userRepository.findByKeycloakId(keycloakId);

        if (existing.isEmpty()) {
            UserEntity user = new UserEntity();
            user.setKeycloakId(keycloakId);
            user.setUsername(jwt.getClaim("preferred_username"));
            user.setEmail(jwt.getClaim("email"));
            user.setFirstName(jwt.getClaim("given_name"));
            user.setLastName(jwt.getClaim("family_name"));

            userRepository.save(user);
        }
    }
} // 5. Closing the class