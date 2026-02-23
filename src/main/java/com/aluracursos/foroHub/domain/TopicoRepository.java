package com.aluracursos.foroHub.domain;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topicos, Long> {
    boolean existsByTitulo(String titulo);

    boolean existsByMensaje(String mensaje);
}
