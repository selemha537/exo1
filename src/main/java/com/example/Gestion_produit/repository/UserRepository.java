package com.example.Gestion_produit.repository;



import java.util.Optional;

import com.example.Gestion_produit.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
extends JpaRepository<User,Long>{

Optional<User>
findByUsername(
String username);

}
