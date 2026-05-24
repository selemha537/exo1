package com.example.Gestion_produit.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.Gestion_produit.entity.Product;

import com.example.Gestion_produit.service.ProductService;

@RestController

@RequestMapping("/api/products")

public class ProductRestController {

private final ProductService service;

public ProductRestController(

ProductService service){

this.service=service;

}

@GetMapping
public List<Product>
allProducts(){

return service
.getAllProducts();

}

}
