package com.substring.easybuy.products.dto;

import java.util.List;
import java.util.UUID;

public class ProductDto {
    private int id;
    private String title;
    private String shorDesc;
    private String longDesc;
    private double price;
    private boolean live;
    private Integer discount;
    private List<CategoryDto> categories;
    private List<String> productImages;
    private List<ReviewDto> reviews;
}
