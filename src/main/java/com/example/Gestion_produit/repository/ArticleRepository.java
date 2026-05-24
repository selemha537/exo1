package com.example.Gestion_produit.repository;

import com.example.Gestion_produit.entity.Article;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository
extends JpaRepository<Article,Long>{

}
