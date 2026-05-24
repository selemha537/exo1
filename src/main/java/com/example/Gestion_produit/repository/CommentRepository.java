package com.example.Gestion_produit.repository;

import com.example.Gestion_produit.entity.Comment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository
extends JpaRepository<Comment,Long>{

}
