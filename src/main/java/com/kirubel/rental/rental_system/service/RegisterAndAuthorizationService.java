package com.kirubel.rental.rental_system.service;

import com.kirubel.rental.rental_system.dto.UserRegistrationDto;
import com.kirubel.rental.rental_system.dto.UserRegistrationResponse;
import com.kirubel.rental.rental_system.model.UserEntity;
import com.kirubel.rental.rental_system.repository.UserRepository;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class RegisterAndAuthorizationService {

    private final UserRepository userRepository;
    @Value("${rental.keycloak.clientSecret}") String clientSecret;

    @Value("${rental.keycloak.url}")
    String url;

    @Value("${rental.keycloak.realm}")
    String  realm;


    @Value("${rental.keycloak.clientID}")
    String clientID;

    @Value("${rental.keycloak.username}")
    String adminUsername;

    @Value("${rental.keycloak.password}")
    String adminPassword;

    public UserRegistrationResponse registerUserInKeycloak(UserRegistrationDto dto) {

        Keycloak keycloak = KeycloakBuilder.builder()
                .serverUrl(url)
                .realm( realm)
                .clientSecret(clientSecret)
                .username(adminUsername)
                .grantType(OAuth2Constants.PASSWORD)
                .password(adminPassword)
                .clientId(clientID)
                .build();

        UserRepresentation user = new UserRepresentation();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEnabled(true);

        CredentialRepresentation cred = new CredentialRepresentation();
        cred.setType(CredentialRepresentation.PASSWORD);
        cred.setValue(dto.getPassword());
        cred.setTemporary(false);
        user.setCredentials(Collections.singletonList(cred));

        Response response = keycloak.realm( realm).users().create(user);

        if (response.getStatus() != 201) {
            throw new RuntimeException("Failed to create user in Keycloak");
        }

        // 🔥 Extract Keycloak UserEntity ID
        String location = response.getHeaderString("Location");
        String keycloakId = location.substring(location.lastIndexOf("/") + 1);

        // 💾 Save in DB
        UserEntity entity = new UserEntity();
        entity.setKeycloakId(keycloakId);
        entity.setUsername(dto.getUsername());
        entity.setEmail(dto.getEmail());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());

        userRepository.save(entity);

        return new UserRegistrationResponse("SUCCESS", "UserEntity registered successfully");
    }

}
