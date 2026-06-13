package com.example.productcatalogservice_may2026.dtos;

import com.example.productcatalogservice_may2026.models.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProductDto {

    private Long id;

    private String name;

    private String description;

    private String imageUrl;

    private Double price;

    private Category category;
}
