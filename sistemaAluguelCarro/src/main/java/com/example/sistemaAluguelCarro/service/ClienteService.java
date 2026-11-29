package com.example.sistemaAluguelCarro.service;

import org.springframework.stereotype.Service;

import com.example.sistemaAluguelCarro.repository.ClienteRepository;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor  
public class ClienteService {
    private final ClienteRepository repo;


}
