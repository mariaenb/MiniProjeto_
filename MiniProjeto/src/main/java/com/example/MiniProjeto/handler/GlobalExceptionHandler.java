package com.example.MiniProjeto.handler;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> tratarValidacao(MethodArgumentNotValidException ex){
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(erro ->
        {
            erros.put(erro.getField(), erro.getDefaultMessage());
        });
        return erros;
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> tratarErro(RuntimeException ex){
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", ex.getMessage());
        return erro;
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT) // Retorna o status 409 (Conflito)
    public Map<String, String> tratarEmailDuplicado(DataIntegrityViolationException ex) {
        Map<String, String> erro = new HashMap<>();

        // Como o unique=true pode ser em outros campos,
        // verificamos se o erro contém a palavra 'email'
        if (ex.getMessage() != null && ex.getMessage().contains("email")) {
            erro.put("erro", "Este e-mail já está cadastrado no sistema.");
        } else {
            erro.put("erro", "Erro de integridade de dados no banco.");
        }

        return erro;
    }
}
