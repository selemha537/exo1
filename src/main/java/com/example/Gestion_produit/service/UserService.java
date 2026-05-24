package com.example.Gestion_produit.service;



import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import com.example.Gestion_produit.entity.Role;
import com.example.Gestion_produit.entity.User;
import com.example.Gestion_produit.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    private final PasswordEncoder encoder;

    public UserService(
            UserRepository repository,
            PasswordEncoder encoder){

        this.repository=repository;
        this.encoder=encoder;
    }

    public void registerUser(
            User user){

        user.setPassword(
                encoder.encode(
                        user.getPassword()));

        user.setRole(
                Role.USER);

        repository.save(user);
    }

}
