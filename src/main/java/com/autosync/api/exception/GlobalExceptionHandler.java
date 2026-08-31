package com.autosync.api.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<MensagemErro> tratarErrosDeRegraDeNegocio(RuntimeException ex){
        MensagemErro erro = new MensagemErro(ex.getMessage());

        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErroDeValidacao>> tratarErrosDeValidacao(MethodArgumentNotValidException ex) {

        List<FieldError> erros = ex.getFieldErrors();

        List<ErroDeValidacao> resposta = erros.stream()
                .map(erro -> new ErroDeValidacao(erro.getField(), erro.getDefaultMessage()))
                .toList();

        return ResponseEntity.badRequest().body(resposta);
    }



    public record MensagemErro(String erro) {}
    public record ErroDeValidacao(String campo, String mensagem){}
}
