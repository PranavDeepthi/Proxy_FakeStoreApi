package org.example.productservice150925.services;

import org.example.productservice150925.dtos.ProductResponseDto;
import org.example.productservice150925.exceptions.ProductNotFoundException;
import org.example.productservice150925.models.Product;

import java.util.List;

public interface ProductService {

    //within out system use models(Product) only
    public Product getSingleProduct(int productId) throws ProductNotFoundException;

    public List<Product> getAllProducts();

    public Product addProduct( //For POST request
            String title, String description, String imageUrl, String category, double price
    ); //Inside the system don't use Dto, so will take Strings, taking all individual entities one by one
}
