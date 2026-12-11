package com.kirubel.rental.rental_system.repository.renter;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kirubel.rental.rental_system.model.renter.Cars;

@Repository
public interface CarsInterfaces extends JpaRepository<Cars,Long> {

}
