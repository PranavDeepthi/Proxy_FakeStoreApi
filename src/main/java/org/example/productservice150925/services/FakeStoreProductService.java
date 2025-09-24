package org.example.productservice150925.services;

import org.example.productservice150925.dtos.FakeStoreDto;
import org.example.productservice150925.dtos.ProductResponseDto;
import org.example.productservice150925.exceptions.ProductNotFoundException;
import org.example.productservice150925.models.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service//telling spring that it's special call whos beans are created used for DI in ProductController
public class FakeStoreProductService implements ProductService{

    //Here we created our own class ApplicationConfiguration which return a Bean
    //why we do this because Spring don't have any annotation for this, so we are doing it manually
    private RestTemplate restTemplate;
    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public Product getSingleProduct(int productId) throws ProductNotFoundException{ //sending model only
        FakeStoreDto fakeStoreDto = restTemplate.getForObject("https://fakestoreapi.com/products/"+productId, FakeStoreDto.class);

        if(fakeStoreDto == null){ //trowing exception here
            throw new ProductNotFoundException(
                    "Product with id" + productId + "not found try a product with id less than 21");
        }

        return fakeStoreDto.toProduct(); //application of coverting FakeStoreDto to ProductResponseDto, JACKSON is doing the conversion internally
    }

    @Override
    public List<Product> getAllProducts(){
        FakeStoreDto[] fakeStoreDtos = restTemplate.getForObject("https://fakestoreapi.com/products", FakeStoreDto[].class);
        //Here JACKSON was not able to convert into List of FakeStoreDto - Generics concept, List Maps are all Generics in Java
        //In Java Generic erases the type, Generic will not have any class info
        //So, we will use List.class instead of List<FakeStoreDto>.class, so here we are using array instead of List, so no Generics

        List<Product> products = new ArrayList<>(); //convert all FakeStoreDtos to Product objects
        for(FakeStoreDto fakeStoreDto : fakeStoreDtos){
            products.add(fakeStoreDto.toProduct());
        }
        return products;
    }

    @Override
    public Product addProduct( //sending model only
            String title,
            String description,
            String imageUrl,
            String category,
            double price){

        FakeStoreDto fakeStoreDto = new FakeStoreDto(); //New Dto object is created to send outside system
        fakeStoreDto.setTitle(title);
        fakeStoreDto.setDescription(description);
        fakeStoreDto.setImage(imageUrl);
        fakeStoreDto.setCategory(category);
        fakeStoreDto.setPrice(price);

        FakeStoreDto response = restTemplate.postForObject(
            "https://fakestoreapi.com/products/",
                fakeStoreDto,
                FakeStoreDto.class
        );
        return fakeStoreDto.toProduct();
    }
}
