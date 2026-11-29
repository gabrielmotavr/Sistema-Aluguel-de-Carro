package com.example.sistemaAluguelCarro.model;


import org.springframework.data.mongodb.core.index.Indexed;

import com.mongodb.lang.NonNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class Automovel {

    @Indexed(unique = true)
    @NonNull 
    private String matricula;
    @NonNull 
    private Integer ano;
    @NonNull 
    private String marca;
    @NonNull 
    private String modelo;
    @NonNull 
    private String placa;
    @NonNull 
    private boolean propriedade;

}
