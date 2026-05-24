package com.example.Gestion_produit.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Gestion_produit.entity.Product;
import com.example.Gestion_produit.repository.ProductRepository;

@Service
public class ProductService {

private final ProductRepository repo;

public ProductService(
ProductRepository repo){

this.repo=repo;

}

public List<Product>
getAllProducts(){

return repo.findAll();

}

public void save(
Product product){

repo.save(product);

}

}
