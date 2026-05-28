package com.substring.easybuy.products.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@Getter
@Setter
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @UuidGenerator()
    private long id;
    private String name;
    @ManyToMany
    private List<Product> products = new ArrayList<>();
}
