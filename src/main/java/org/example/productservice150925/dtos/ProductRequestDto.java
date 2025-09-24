package org.example.productservice150925.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto { //Always use a different Dto for request and response. just a conventional way
    private int id;
    private String title;
    private String description;
    private double price;
    private String image;
    private String category;
}
