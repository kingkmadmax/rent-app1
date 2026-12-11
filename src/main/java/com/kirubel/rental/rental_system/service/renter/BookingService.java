package com.kirubel.rental.rental_system.service.renter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kirubel.rental.rental_system.dto.renter.BookingDto;
import com.kirubel.rental.rental_system.model.renter.Booking;
import com.kirubel.rental.rental_system.repository.renter.BookingRepository;
@Service
public class BookingService {

@Autowired
private BookingRepository bookingRepository;

public Booking createBooking(BookingDto req, String userId) {

    Booking booking = new Booking();

    // USER (Keycloak)
    booking.setUserId(userId);

    // PERSONAL
    booking.setName(req.getPersonal().getName());
    booking.setEmail(req.getPersonal().getEmail());
    booking.setPhone(req.getPersonal().getPhone());
    booking.setFid(req.getPersonal().getFid());

    // RENTAL
    booking.setLocation(req.getRental().getLocation());
    booking.setReceiveDate(req.getRental().getReceiveDate());
    booking.setReturnDate(req.getRental().getReturnDate());

    // BIOMETRIC
    booking.setFaceImage(req.getBiometric().getFaceImage());
    booking.setIdImage(req.getBiometric().getIdImage());

    booking.setStatus("PENDING");

    return bookingRepository.save(booking);
}
}