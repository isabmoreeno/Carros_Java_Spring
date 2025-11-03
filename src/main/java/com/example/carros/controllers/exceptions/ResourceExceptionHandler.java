package com.example.carros.controllers.exceptions;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ResourceExceptionHandler {

    // 1. Tratamento para IDs não encontrados (GET por ID, DELETE por ID) -> 404 NOT FOUND
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<StandardError> entityNotFoundException(EntityNotFoundException exception,
            HttpServletRequest request) {

        StandardError error = new StandardError();
        HttpStatus status = HttpStatus.NOT_FOUND;

        error.setError("Recurso não encontrado");
        error.setMessage(exception.getMessage());
        error.setPath(request.getRequestURI());
        error.setStatus(status.value());
        error.setTimeStamp(Instant.now());

        return ResponseEntity.status(status).body(error);
    }


    // 2. Tratamento para erros de validação de campo (@NotBlank, @Min, @Valid) -> 422 UNPROCESSABLE_ENTITY
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> validationException(MethodArgumentNotValidException exception,
            HttpServletRequest request) {

        ValidationError error = new ValidationError();
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;

        error.setError("Erro de Validação");
        error.setMessage("Um ou mais campos estão inválidos"); // Mensagem genérica mais clara
        error.setPath(request.getRequestURI());
        error.setStatus(status.value());
        error.setTimeStamp(Instant.now());

        // Adiciona as mensagens de erro específicas dos campos à lista 'errors'
        exception.getBindingResult()
                .getFieldErrors()
                .forEach(e -> error.addError("Campo '" + e.getField() + "': " + e.getDefaultMessage()));

        return ResponseEntity.status(status).body(error);
    }
}