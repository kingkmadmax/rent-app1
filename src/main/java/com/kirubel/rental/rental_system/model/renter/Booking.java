package com.kirubel.rental.rental_system.model.renter;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔐 KEYCLOAK USER
    private String userId;

    // PERSONAL
    private String name;
    private String email;
    private String phone;
    private String fid;

    // RENTAL
    private String location;
    private LocalDate receiveDate;
    private LocalDate returnDate;

    // BIOMETRIC
    private String faceImage;
    private String idImage;

    private String status;
}