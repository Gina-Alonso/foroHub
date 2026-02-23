package com.aluracursos.foroHub.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoNuevoDTO(
        @NotBlank(message = "{titulo.obligatorio}") String titulo,
        @NotBlank(message = "{mensaje.obligatorio}") String mensaje,
        @NotBlank(message = "{curso.obligatorio}") String curso,
        @NotNull(message = "{idAutor.obligatorio}") Long idAutor
) {
}
