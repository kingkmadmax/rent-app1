package com.kirubel.rental.rental_system.model.renter;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class SpecificationProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String label;
    private String value;
    private long catagoryid;
    private String catagory;
}