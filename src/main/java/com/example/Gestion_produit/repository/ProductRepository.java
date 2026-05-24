package com.example.Gestion_produit.repository;

import com.example.Gestion_produit.entity.Product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
extends JpaRepository<Product,Long>{

}

