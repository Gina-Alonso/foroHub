package com.aluracursos.foroHub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoActualizarDTO(
         String titulo,
         String mensaje,
         String curso) {
}
