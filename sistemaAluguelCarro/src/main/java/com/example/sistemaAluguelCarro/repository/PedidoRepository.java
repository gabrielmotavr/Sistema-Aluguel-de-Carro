package com.example.sistemaAluguelCarro.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sistemaAluguelCarro.model.Pedido;

public interface PedidoRepository extends MongoRepository<Pedido, String>{
    
}
