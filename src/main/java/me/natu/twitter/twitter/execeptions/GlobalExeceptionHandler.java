package me.natu.twitter.twitter.execeptions;

import me.natu.twitter.twitter.dto.ExeceptionDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExeceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFoundException(NotFoundException ex){
        ExeceptionDTO exp = new ExeceptionDTO(LocalDateTime.now(), ex.getMessage(), HttpStatus.NOT_FOUND.value(), "Recurso não encontrado!");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exp);
    }

    @ExceptionHandler(InternalExeception.class)
    public ResponseEntity<Object> handleInternalExeception(InternalExeception ex){
        ExeceptionDTO exp = new ExeceptionDTO(LocalDateTime.now(), ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value(), "Erro interno de servidor!");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exp);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Object> handleBadCredentialsException(BadCredentialsException ex){
        ExeceptionDTO exp = new ExeceptionDTO(LocalDateTime.now(), ex.getMessage(), HttpStatus.UNAUTHORIZED.value(), "Senha ou usuario invalido!");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(exp);
    }



}
