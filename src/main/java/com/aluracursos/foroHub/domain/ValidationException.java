package com.aluracursos.foroHub.domain;

public class ValidationException extends RuntimeException{
    public ValidationException(String mensaje){
        super(mensaje);
    }
}
