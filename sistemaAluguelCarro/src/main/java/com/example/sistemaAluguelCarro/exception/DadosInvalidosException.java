package com.example.sistemaAluguelCarro.exception;

/**
 * Lançada quando o id informado não existe na coleção "produtos".
 * O GlobalExceptionHandler transforma esta exceção em HTTP 404 (Not Found).
 */
public class DadosInvalidosException extends RuntimeException {

    public DadosInvalidosException(String message) {
        super(message);
    }
}