package com.substring.easybuy.products.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @UuidGenerator
    private UUID id;
    private  String title;
    private String shortDesc;
    @Lob
    private String longDesc;
    private double price;
    private boolean live = false;
    private boolean published;
    private UUID categoryId;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> ProductImages = new ArrayList<>();

    @ManyToMany(mappedBy = "products")
    private List<Category> categories = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews = new ArrayList<>();



}
