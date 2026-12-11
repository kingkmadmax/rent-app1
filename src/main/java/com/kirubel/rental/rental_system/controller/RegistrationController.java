package com.kirubel.rental.rental_system.controller;

import com.kirubel.rental.rental_system.dto.UserRegistrationDto;
import com.kirubel.rental.rental_system.dto.UserRegistrationResponse;
import com.kirubel.rental.rental_system.dto.renter.ProductList;
import com.kirubel.rental.rental_system.service.RegisterRentalService;
import com.kirubel.rental.rental_system.service.RegisterAndAuthorizationService; 
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegisterAndAuthorizationService registrationService;
    private final RegisterRentalService productServices;

    // 1. Open endpoint for new users
    @PostMapping("/register")
    public UserRegistrationResponse register(@RequestBody UserRegistrationDto dto) {
        return registrationService.registerUserInKeycloak(dto);
    }

    // 2. Protected endpoint (Requires Keycloak JWT)
    @GetMapping("/getlist")
    public ProductList getall(@AuthenticationPrincipal Jwt jwt) {
        return productServices.getall(jwt);
    }
}