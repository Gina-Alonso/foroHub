package com.aluracursos.foroHub.dto;

import com.aluracursos.foroHub.domain.Estatus;
import com.aluracursos.foroHub.domain.Topicos;

import java.time.LocalDateTime;

public record TopicoDetalleDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        Estatus estatus,
        String usuario,
        String curso
) {
    public TopicoDetalleDTO(Topicos topico){
        this(topico.getId(), topico.getTitulo(), topico.getMensaje(), topico.getFechaCreacion(), topico.getEstatus(), topico.getUsuario().getNombre(),topico.getCurso());
    }
}
