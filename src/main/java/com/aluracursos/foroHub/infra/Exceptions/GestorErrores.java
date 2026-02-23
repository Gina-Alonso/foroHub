package com.aluracursos.foroHub.infra.Exceptions;

import com.aluracursos.foroHub.domain.ValidationException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GestorErrores {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity gestionar404(){return ResponseEntity.notFound().build();}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity gestionarError400(MethodArgumentNotValidException exception){
        var errores = exception.getFieldErrors();
        return ResponseEntity.badRequest().body(errores.stream().map(DatosErrorValidacion::new).toList());
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity gestionarErrorValidacion(ValidationException exception){
        return ResponseEntity.badRequest().body(exception.getMessage());
    }
    public record DatosErrorValidacion(String campo, String mensage){
        public DatosErrorValidacion(FieldError error){
            this(error.getField(), error.getDefaultMessage());
        }
    }
}
