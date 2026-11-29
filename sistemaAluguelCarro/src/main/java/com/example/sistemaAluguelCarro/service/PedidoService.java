package com.example.sistemaAluguelCarro.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sistemaAluguelCarro.exception.DadosInvalidosException;
import com.example.sistemaAluguelCarro.exception.PedidoNaoEncontradoException;
import com.example.sistemaAluguelCarro.model.Pedido;
import com.example.sistemaAluguelCarro.repository.PedidoRepository;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class PedidoService {
    private final PedidoRepository repo;

    public Pedido criarPedido(Pedido pedido){
        //validar(pedido);
        pedido.setId(null);
        //limpar(pedido);
        return repo.save(pedido);
            
    }

    public List<Pedido> listarPedidos(){
        try{
           return repo.findAll();
       }catch(Exception e){
        System.err.println("Erro geral ao criar pedido: "+e);
       } return repo.findAll();
    }

    public Pedido buscarPorId(String idPedido){
        return repo.findById(idPedido)
                .orElseThrow(() -> new PedidoNaoEncontradoException(idPedido));
    }
    
    /** Validação simples dos campos (lança 400 pelo GlobalExceptionHandler). */
    private void validar(Pedido pedido) {
        if (pedido == null) {
            throw new DadosInvalidosException("Envie os dados do pedido no corpo da requisição.");
        }
        if (pedido.getDescricao() == null || pedido.getDescricao().isBlank()) {
            throw new DadosInvalidosException("A descrição do pedido é obrigatório.");
        }
        
    }


    public Pedido modificarPedido(String idPedido, Pedido dados){
        System.out.println("id pedido: "+idPedido);
        Pedido existente = buscarPorId(idPedido);
        validar(dados);
        existente.setDescricao(dados.getDescricao());
        existente.setAutomoveis(dados.getAutomoveis());
        existente.setDataFim(dados.getDataFim());
        existente.setDataInicio(dados.getDataInicio());
        existente.setStatusPedido(dados.getStatusPedido());

        return repo.save(existente);
    }

    public void deletarPedido(String idPedido){
        if(!repo.existsById(idPedido)){
            throw new PedidoNaoEncontradoException(idPedido);
        }
        repo.deleteById(idPedido);
        
    }

        /** Remove espaços sobrando e arredonda o preço para centavos. */

}
