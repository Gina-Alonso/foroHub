package com.aluracursos.foroHub.domain;

import com.aluracursos.foroHub.controller.TopicoNuevoDTO;
import com.aluracursos.foroHub.dto.TopicoActualizarDTO;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "Topico")
@Table(name = "topicos")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topicos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion;
    @Enumerated(EnumType.STRING)
    private Estatus estatus;
    private String curso;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    //private Respuesta respuesta;

    public Topicos(@Valid TopicoNuevoDTO datosTopico, LocalDateTime fechaCreacion, Usuario usuario) {
        this.id = null;
        this.titulo = datosTopico.titulo();
        this.mensaje= datosTopico.mensaje();
        this.curso=datosTopico.curso();
        this.fechaCreacion= fechaCreacion;
        this.estatus = Estatus.ACTIVO;
        this.usuario = usuario;
    }

    public void actualizar(@Valid TopicoActualizarDTO datosTopico) {
        if (datosTopico.titulo() != null){
            titulo = datosTopico.titulo();
        }
        if (datosTopico.mensaje() != null){
            mensaje = datosTopico.mensaje();
        }
        if (datosTopico.curso() != null){
            curso = datosTopico.curso();
        }
    }
}
