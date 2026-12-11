package com.kirubel.rental.rental_system.repository.renter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kirubel.rental.rental_system.model.renter.Booking;


@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
}