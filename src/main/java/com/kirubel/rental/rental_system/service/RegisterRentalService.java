package com.kirubel.rental.rental_system.service;

import com.kirubel.rental.rental_system.dto.UserRegistrationDto;
import com.kirubel.rental.rental_system.dto.UserRegistrationResponse;
import com.kirubel.rental.rental_system.dto.renter.ProductList;
import com.kirubel.rental.rental_system.model.UserEntity;
import com.kirubel.rental.rental_system.model.renter.Cars;
import com.kirubel.rental.rental_system.model.renter.House;
import com.kirubel.rental.rental_system.model.renter.ProductsModel;
import com.kirubel.rental.rental_system.repository.UserRepository;
import com.kirubel.rental.rental_system.repository.renter.CarsInterfaces;
import com.kirubel.rental.rental_system.repository.renter.HouseInterfaces;
import com.kirubel.rental.rental_system.repository.renter.ProductInterfaces;

import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegisterRentalService {

    // 1. Repository Injections (Required for the methods to work)
    private final UserRepository userRepository;
    private final CarsInterfaces carsInterfaces;
    private final HouseInterfaces houseInterfaces;
    private final ProductInterfaces productInterfaces;

    // 2. Keycloak Properties from application.properties
    @Value("${rental.keycloak.url}") String url;
    @Value("${rental.keycloak.realm}") String  realm;
    @Value("${rental.keycloak.clientID}") String clientID;
    @Value("${rental.keycloak.username}") String adminUser;
    @Value("${rental.keycloak.password}") String adminPass;

    /**
     * REGISTRATION: Creates a user in Keycloak and then mirrors them in PostgreSQL.
     */
    public UserRegistrationResponse registerUserInKeycloak(UserRegistrationDto dto) {
        Keycloak keycloak = KeycloakBuilder.builder()
                .serverUrl(url)
                .realm(realm)
                .username(adminUser)
                .password(adminPass)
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

        try (Response response = keycloak.realm(realm).users().create(user)) {
            if (response.getStatus() != 201) {
                throw new RuntimeException("Keycloak registration failed with status: " + response.getStatus());
            }

            // Extract the unique ID Keycloak generated
            String path = response.getLocation().getPath();
            String keycloakId = path.substring(path.lastIndexOf('/') + 1);

            // Save the user profile to your local PostgreSQL database
            UserEntity entity = new UserEntity();
            entity.setKeycloakId(keycloakId);
            entity.setUsername(dto.getUsername());
            entity.setEmail(dto.getEmail());
            userRepository.save(entity);

            return new UserRegistrationResponse("SUCCESS", "User saved to Keycloak and Postgres");
        } finally {
            keycloak.close();
        }
    }

    /**
     * DASHBOARD: Fetches all cars, houses, and products for the main list.
     */
    public ProductList getall(Jwt jwt) {
        // Fetch all data from PostgreSQL
        List<Cars> cars = carsInterfaces.findAll();
        List<House> houses = houseInterfaces.findAll();
        List<ProductsModel> products = productInterfaces.findAll();

        // Build the response DTO
        ProductList response = new ProductList();
        response.setCars(cars);
        response.setHouses(houses);
        response.setProduct(products);
        response.setStatus("SUCCESS");
        response.setMessage("Data retrieved successfully");

        return response;
    }

    /**
     * CREATE PRODUCT: Saves a general product item to the database.
     */
    public String createProduct(ProductsModel product, Jwt jwt) {
        productInterfaces.save(product);
        return "Product created successfully";
    }
}