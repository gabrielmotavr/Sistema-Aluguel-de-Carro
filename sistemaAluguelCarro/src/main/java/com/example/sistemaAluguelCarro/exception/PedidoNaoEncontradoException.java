package com.example.sistemaAluguelCarro.exception;

/**
 * Lançada quando o id informado não existe na coleção "produtos".
 * O GlobalExceptionHandler transforma esta exceção em HTTP 404 (Not Found).
 */
public class PedidoNaoEncontradoException extends RuntimeException {

    public PedidoNaoEncontradoException(String id) {
        super("Pedido com id " + id + " não encontrado no sistema.");
    }
}