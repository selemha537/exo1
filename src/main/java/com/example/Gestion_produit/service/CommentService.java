package com.example.Gestion_produit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Gestion_produit.entity.Comment;
import com.example.Gestion_produit.repository.CommentRepository;

@Service
public class CommentService {

    private final CommentRepository repository;

    public CommentService(
            CommentRepository repository){

        this.repository=repository;
    }

    public List<Comment>
    getAllComments(){

        return repository.findAll();
    }

    public void saveComment(
            Comment comment){

        repository.save(comment);
    }

}
