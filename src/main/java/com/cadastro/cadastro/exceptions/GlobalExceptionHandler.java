package com.cadastro.cadastro.exceptions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailJaCadastradoException.class)
    public ResponseEntity<String> TratarEmailDuplicado(EmailJaCadastradoException erro){
            return ResponseEntity.status(409).body(erro.getMessage());}

}

