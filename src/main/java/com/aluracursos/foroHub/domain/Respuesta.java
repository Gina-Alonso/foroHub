package com.aluracursos.foroHub.domain;

import java.time.LocalDate;

public class Respuesta {
    private Long id;
    private String mensaje;
    private Topicos topico;
    private LocalDate fechaCreacion;
    private Usuario autor;
    private boolean solucion;
}
