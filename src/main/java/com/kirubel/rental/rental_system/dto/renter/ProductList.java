package com.kirubel.rental.rental_system.dto.renter;

import lombok.Data;

import java.util.List;

import com.kirubel.rental.rental_system.model.renter.Cars;
import com.kirubel.rental.rental_system.model.renter.House;
import com.kirubel.rental.rental_system.model.renter.ProductsModel;
@Data
public class ProductList {

    private List<ProductsModel> product;
    private List<Cars> cars;
    private List<House> houses;
    private String status;
    private String message;

}
