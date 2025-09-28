package org.example.productservice150925.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

@Entity  //we tell the DB to create a table for Category - we have to add dependencies for JPA (go to start.spring.io)
public class Category extends BaseModel{
    private String title;
    @OneToMany(mappedBy = "category")
    List<Product> products;
}
