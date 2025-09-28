package org.example.productservice150925.dtos;

import lombok.Getter;
import lombok.Setter;
import org.example.productservice150925.models.Category;
import org.example.productservice150925.models.Product;

@Getter
@Setter
public class FakeStoreDto {
    private Long id;
    private String title;
    private String description;
    private double price;
    private String image;
    private String category;


    public Product toProduct() { //sending model only
        Product product = new Product(); //within system Product only
        product.setId(id);
        product.setTitle(title);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(image);

        //product.setCategory(category); //it's a category obj so can't use this code
        Category categoryObj = new Category(); //Need to create Category obj first
        categoryObj.setTitle(category);
        product.setCategory(categoryObj); //Now we can set it

        return product;
    }
}
