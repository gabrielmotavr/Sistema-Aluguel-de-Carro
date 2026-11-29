package com.example.sistemaAluguelCarro.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public abstract class Cliente {
    private String rg;
    private String cpf;
    private String nome;
    private Endereco endereco;
    private String profissao;
    private Agente empregador;
    private List<String> rendimentos;


    public abstract void criarPedido(Pedido pedido);
    public abstract void modificarPedido(String idPedido);
    public abstract void consultarPedido(String idPedido);
    public abstract void cancelarPedido(String idPedido);
    

}
