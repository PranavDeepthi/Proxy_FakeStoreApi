package org.example.productservice150925.controllers;

import org.example.productservice150925.dtos.ErrorDto;
import org.example.productservice150925.dtos.ProductRequestDto;
import org.example.productservice150925.dtos.ProductResponseDto;
import org.example.productservice150925.exceptions.ProductNotFoundException;
import org.example.productservice150925.models.Product;
import org.example.productservice150925.services.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.View;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    private final View error;
    private ProductService productService;//calling product service using Dependency Injection
    private ModelMapper modelMapper;

    public ProductController(ProductService productService, ModelMapper modelMapper, View error) { //constructer for DI
        this.productService = productService;
        this.modelMapper = modelMapper;
        this.error = error;
    }


    @GetMapping("/products/{id}")
    public ProductResponseDto getProductDetails(@PathVariable("id")  int productId) throws ProductNotFoundException{
        //it will map Product to ProductResponseDto and send it back to the client
        Product product = productService.getSingleProduct(productId); //We want to convert into ProductResponseDto, so we use ModelMapper
        //return modelMapper.map(product, ProductResponseDto.class); getting "category": "org.example.productservice150925.models.Category@3d87b2ca" as output
        return convertToProductResponseDto(product); //Now output is "category": "jewelery"
    }

    @GetMapping("/products")
    public List<ProductResponseDto> getAllProducts() {
        List<Product> products = productService.getAllProducts(); //we have to Map
        List<ProductResponseDto> productResponseDtos = new ArrayList<>();//got the list convert it into ProductResponseDto because that is the response
        for(Product product : products){
            productResponseDtos.add(convertToProductResponseDto(product));
        }
        return productResponseDtos;
    }

    @PostMapping("/products")//For POST request or add new product
    public ResponseEntity<ProductResponseDto> createNewProduct(@RequestBody ProductRequestDto productRequestDto){ //catching the response(request body) from postman
        Product product = productService.addProduct(
                productRequestDto.getTitle(), // we don't have to write get method, Getter and Setter is doing this for me
                productRequestDto.getDescription(),
                productRequestDto.getImage(),
                productRequestDto.getCategory(),
                productRequestDto.getPrice()
        );
        //return convertToProductResponseDto(product); old code before Response Entity, so commented
        ProductResponseDto productResponseDto = convertToProductResponseDto(product);
        return new ResponseEntity<>(productResponseDto, HttpStatus.CREATED);
    }

    //to convert the category into proper string not the below, it just converted the object into string
    //"category": "org.example.productservice150925.models.Category@3d87b2ca"
    //fetch the String and put it in Dto
    private ProductResponseDto convertToProductResponseDto(Product product){
        String categoryTitle = product.getCategory().getTitle();
        ProductResponseDto productResponseDto = modelMapper.map(product, ProductResponseDto.class);
        productResponseDto.setCategory(categoryTitle);
        return productResponseDto; //Fetching the string and overwriting the category field with the string
        //fetched, mapped and overwrote the category field with the string
    }

    //Add Exception Handler, Service has thrown exception, we want to catch it and send it to client
//commented because we have added this Exception in ControllerAdvice
//    @ExceptionHandler(ProductNotFoundException.class) //telling Spring that it's a special class, create an obj of it and whenever required send it back
//    public ResponseEntity<ErrorDto> handleProductNotFoundException(ProductNotFoundException productNotFoundException){
//        ErrorDto errorDto = new ErrorDto();
//        errorDto.setMessage(productNotFoundException.getMessage());
//        return new ResponseEntity<>(errorDto, HttpStatus.NOT_FOUND); //Response Entity provided by Spring Web helps us to send back the error message to the client
//        //we should change other responses to ResponseEntity so we can send back correct error message to the client instead of default 200 provide by Postman
//    }
}
