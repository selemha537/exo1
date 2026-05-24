package com.example.Gestion_produit.controller;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

import com.example.Gestion_produit.entity.Product;
import com.example.Gestion_produit.service.ProductService;

@Controller
public class ProductController {

private final ProductService service;

public ProductController(
ProductService service){

this.service=service;

}

@GetMapping("/products")

public String products(
Model model){

model.addAttribute(
"products",

service.getAllProducts());

return "products/list";

}

@GetMapping(
"/products/form")

public String form(
Model model){

model.addAttribute(
"product",

new Product());

return
"products/form";

}

@PostMapping(
"/products/save")

public String save(

Product product){

service.save(
product);

return
"redirect:/products";

}

}
