package com.example.sistemaAluguelCarro.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.sistemaAluguelCarro.model.User;

@Repository 
public interface UserRepository extends MongoRepository<User, String>{
    // Métodos de CRUD já estão disponíveis:
        // findAll, findById, save, saveAll, deleteById, existsById, count

        // O Spring Data monta a consulta a partir do nome do método:

        // encontra pelo username
      
        Optional<User> findByUsername(String username);
        List<User> findByEmail(String email);
        boolean existsByUsername(String username);
        boolean existsByEmail(String email);
    }
