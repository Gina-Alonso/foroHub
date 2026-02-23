package com.aluracursos.foroHub.controller;

import com.aluracursos.foroHub.domain.ValidationException;
import com.aluracursos.foroHub.dto.TopicoActualizarDTO;
import com.aluracursos.foroHub.dto.TopicoDetalleDTO;
import com.aluracursos.foroHub.domain.TopicoRepository;
import com.aluracursos.foroHub.domain.Topicos;
import com.aluracursos.foroHub.domain.UsuarioRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
public class TopicoController {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private TopicoRepository topicoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity registrarTopico(@RequestBody @Valid TopicoNuevoDTO datosTopico){
        if (topicoRepository.existsByTitulo(datosTopico.titulo())){
            throw new ValidationException("Ya existe un topico con el mismo titulo");
        }
        if (topicoRepository.existsByMensaje(datosTopico.mensaje())){
            throw new ValidationException("Ya existe un topico con el mismo mensaje");
        }
        System.out.println(datosTopico);
        var fechaCreacion = LocalDateTime.now();
        var usuario = usuarioRepository.findById(datosTopico.idAutor()).get();
        var topico = new Topicos(datosTopico, fechaCreacion, usuario);
        topicoRepository.save(topico);
        return ResponseEntity.created(null).body(new TopicoDetalleDTO(topico));
    }

    @GetMapping
    public ResponseEntity mostrarTopicos(){
        var t = topicoRepository.findAll();
        var topic = t.stream().map(TopicoDetalleDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok(topic);
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id){
        var topico = topicoRepository.getReferenceById(id);
        return ResponseEntity.ok(new TopicoDetalleDTO(topico));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity actualizarTopico(@PathVariable Long id, @RequestBody @Valid TopicoActualizarDTO datosTopico){
         var topico = topicoRepository.getReferenceById(id);
         topico.actualizar(datosTopico);
         return ResponseEntity.ok(new TopicoDetalleDTO(topico));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id){
        if (topicoRepository.existsById(id)){
            topicoRepository.deleteById(id);
        }else {
            throw new ValidationException("El topico con el id proporcionado no existe");
        }

        return ResponseEntity.noContent().build();
    }
}
