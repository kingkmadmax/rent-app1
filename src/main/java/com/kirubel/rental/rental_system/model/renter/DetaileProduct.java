package com.kirubel.rental.rental_system.model.renter;



import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "product_details")
public class DetaileProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 1000)
    private String description;

    private String features;

    @Column(name = "package_info")
    private String packageInfo;

    private String warranty;
}