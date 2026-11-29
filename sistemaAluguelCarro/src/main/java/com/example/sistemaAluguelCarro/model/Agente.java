package com.example.sistemaAluguelCarro.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class Agente {
    private String nomeAgente;

    public void modifica(){};
    public void avalia(){};
}
