package com.example.Gestion_produit.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Gestion_produit.entity.Article;
import com.example.Gestion_produit.repository.ArticleRepository;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(
            ArticleRepository repository){

        this.repository=repository;
    }

    public List<Article>
    getAllArticles(){

        return repository.findAll();
    }

    public void saveArticle(
            Article article){

        repository.save(article);
    }

}
