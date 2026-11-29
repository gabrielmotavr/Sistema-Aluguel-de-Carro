package com.example.sistemaAluguelCarro.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sistemaAluguelCarro.model.Cliente;

public interface ClienteRepository extends MongoRepository<Cliente, String>{
   // Métodos de CRUD já estão disponíveis:
        // findAll, findById, save, saveAll, deleteById, existsById, count

        // O Spring Data monta a consulta a partir do nome do método:

    
}
