package com.example.sistemaAluguelCarro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.sistemaAluguelCarro.model.Pedido;
import com.example.sistemaAluguelCarro.service.PedidoService;

import lombok.AllArgsConstructor;

@RestController 
@RequestMapping("/api/pedidos")
@AllArgsConstructor 
public class PedidoController {
    private final PedidoService service;

    @GetMapping
    public List<Pedido> listarPedidos(){
        return service.listarPedidos();
    }

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody Pedido pedido){
        Pedido criado = service.criarPedido(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{idPedido}")
    public ResponseEntity<Pedido> modificarPedido(@PathVariable String idPedido, @RequestBody Pedido pedido){
        System.out.println("idpedido: "+idPedido);
        Pedido modificado = service.modificarPedido(idPedido, pedido);
        return ResponseEntity.status(HttpStatus.OK).body(modificado);
    }

    @DeleteMapping("/{idPedido}")
    public ResponseEntity<Pedido> deletarPedido(@PathVariable String idPedido){
        service.deletarPedido(idPedido);
        return ResponseEntity.status(HttpStatus.OK).body(null);
    }
}
