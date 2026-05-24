package com.example.Gestion_produit.controller;



import com.example.Gestion_produit.entity.Article;

import com.example.Gestion_produit.service.ArticleService;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

@Controller

@RequestMapping("/articles")

public class ArticleController {

private final ArticleService service;

public ArticleController(

ArticleService service){

this.service=service;

}

@GetMapping
public String articles(
Model model){

model.addAttribute(
"articles",

service.getAllArticles());

return
"articles/list";

}

@GetMapping("/form")

public String form(
Model model){

model.addAttribute(
"article",

new Article());

return
"articles/form";

}

@PostMapping("/save")

public String save(

Article article){

service.saveArticle(
article);

return
"redirect:/articles";

}

}
