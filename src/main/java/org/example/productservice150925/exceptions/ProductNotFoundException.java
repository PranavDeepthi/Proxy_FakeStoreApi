package org.example.productservice150925.exceptions;

public class ProductNotFoundException extends Exception{ //we are extending the Exception parent class
    public ProductNotFoundException(String message) { //whatever String msg it will pass to the parent class
        super(message);
    }
}
