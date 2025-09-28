package org.example.productservice150925.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import org.example.productservice150925.models.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity //we tell the DB to create a table for Product - we have to add dependencies for JPA (go to start.spring.io)
public class Product extends BaseModel{
    private String title;
    private String description;
    private double price;
    private String imageUrl;
    @ManyToOne(cascade = {CascadeType.PERSIST}) //Cascading - if there is a product with a new category that doesn't exist in the DB, create that category
    private Category category;
}
