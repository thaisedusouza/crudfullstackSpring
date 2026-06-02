package com.exemplo.gatewayservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalErrorHandler {

    // 1. Captura erros gerais do sistema (como códigos quebrando ou serviços nulos)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponseDTO> tratarErrosGerais(Exception ex) {
        ErroResponseDTO erro = new ErroResponseDTO(
            HttpStatus.INTERNAL_SERVER_ERROR.value(), 
            "Erro interno no Gateway: " + ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // 2. Captura rotas que não existem (404 de verdade dentro do gateway)
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErroResponseDTO> tratarRotaNaoEncontrada(NoHandlerFoundException ex) {
        ErroResponseDTO erro = new ErroResponseDTO(
            HttpStatus.NOT_FOUND.value(), 
            "Essa rota nao existe na portaria do Gateway: " + ex.getRequestURL()
        );
        return new ResponseEntity<>(erro, HttpStatus.NOT_FOUND);
    }
}