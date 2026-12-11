package com.kirubel.rental.rental_system.dto.renter;

import lombok.Data;

@Data
public class BookingDto {

    private PersonalDTo personal;
    private RentalDTO rental;
    private BiometricDTO biometric;
}