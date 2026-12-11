package com.kirubel.rental.rental_system.dto.renter;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RentalDTO {
    private String location;
    private LocalDate receiveDate;
    private LocalDate returnDate;
}