package com.example.sistemaAluguelCarro.model;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;

import com.example.sistemaAluguelCarro.model.enums.StatusPedido;
import com.mongodb.lang.NonNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class Pedido {
    @Indexed (unique = true)
    @Id
    private String id;
    @NonNull
    private String descricao;
    @NonNull
    private LocalDate dataInicio;
    @NonNull
    private LocalDate dataFim;
    @NonNull
    private ArrayList<Automovel> automoveis;
    private StatusPedido statusPedido;
    private Cliente cliente;
}
