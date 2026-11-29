package com.example.sistemaAluguelCarro.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.sistemaAluguelCarro.model.User;
import com.example.sistemaAluguelCarro.repository.UserRepository;


@Service 
public class MongoUserDetailsService implements UserDetailsService {
    private final UserRepository repo;
    // construtor...
    public MongoUserDetailsService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        User u = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
        return org.springframework.security.core.userdetails.User
                .withUsername(u.getUsername())
                .password(u.getPassword())   // já em BCrypt
                .roles(u.getRole().toString())          // ex.: "USER" ou "ADMIN"
                .build();
    }

}