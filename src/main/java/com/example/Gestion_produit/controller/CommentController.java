package com.example.Gestion_produit.controller;


import com.example.Gestion_produit.entity.Comment;

import com.example.Gestion_produit.service.CommentService;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;

@Controller

@RequestMapping("/comments")

public class CommentController {

private final CommentService service;

public CommentController(

CommentService service){

this.service=service;

}

@GetMapping
public String comments(
Model model){

model.addAttribute(
"comments",

service.getAllComments());

return
"comments/list";

}

@PostMapping("/save")

public String save(

Comment comment){

service.saveComment(
comment);

return
"redirect:/comments";

}

}
