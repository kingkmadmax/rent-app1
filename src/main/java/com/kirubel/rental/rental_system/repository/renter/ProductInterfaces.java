package com.kirubel.rental.rental_system.repository.renter;

import com.kirubel.rental.rental_system.dto.renter.ProductList;
import com.kirubel.rental.rental_system.model.renter.ProductsModel;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductInterfaces extends JpaRepository<ProductsModel,Long> {
}
