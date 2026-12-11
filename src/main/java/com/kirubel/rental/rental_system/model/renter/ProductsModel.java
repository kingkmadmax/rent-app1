package com.kirubel.rental.rental_system.model.renter;

import com.kirubel.rental.rental_system.model.renter.SpecificationProduct;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity

public class ProductsModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String name;
    private String category;
    private double deposite;
    private String conditon;
    private String location;
    private double price;
    private double rating;
    private String dateAdded;
    private int reviews;
    private String status;
    @OneToOne
    @JoinColumn()
    private DetaileProduct details;
    @OneToOne
    @JoinColumn()
    private SpecificationProduct specifications;
    private String image;


}
