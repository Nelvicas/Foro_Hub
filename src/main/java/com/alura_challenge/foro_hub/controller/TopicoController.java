package com.alura_challenge.foro_hub.controller;

import com.alura_challenge.foro_hub.model.Topico;
import com.alura_challenge.foro_hub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    // Listar todos los tópicos
    @GetMapping
    public List<Topico> listarTopicos() {
        return topicoRepository.findAll(
                PageRequest.of(0, 10, Sort.by("fechaCreacion").ascending())
        ).getContent();
    }

    // Obtener un tópico por ID
    @GetMapping("/{id}")
    public ResponseEntity<Topico> obtenerTopico(@PathVariable Long id) {
        return topicoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear un nuevo tópico
    @PostMapping
    public ResponseEntity<?> crearTopico(@RequestBody @Valid Topico topico) {

        // Verificar duplicados por título y mensaje
        boolean existe = topicoRepository.existsByTituloAndMensaje(topico.getTitulo(), topico.getMensaje());
        if (existe) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un tópico con el mismo título y mensaje");
        }

        // Asignar fecha de creación
        topico.setFechaCreacion(LocalDateTime.now());

        // Guardar en la base de datos
        Topico guardado = topicoRepository.save(topico);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }


    @GetMapping("/buscar")
    public List<Topico> buscarPorCursoYAño(
            @RequestParam String curso,
            @RequestParam int anio
    ) {
        LocalDateTime inicio = LocalDateTime.of(anio, 1, 1, 0, 0);
        LocalDateTime fin = LocalDateTime.of(anio, 12, 31, 23, 59, 59);
        return topicoRepository.findByCursoAndFechaCreacionBetween(curso, inicio, fin);
    }


    @GetMapping("/paginado")
    public List<Topico> listarConPaginacion(
            @PageableDefault(size = 5, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return topicoRepository.findAll(pageable).getContent();
    }



    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid Topico topicoActualizado
    ) {
        // Verificar si el tópico existe
        return topicoRepository.findById(id).map(topico -> {

            // Verificar duplicados (excepto él mismo)
            boolean duplicado = topicoRepository.existsByTituloAndMensaje(topicoActualizado.getTitulo(), topicoActualizado.getMensaje())
                    && !(topico.getTitulo().equals(topicoActualizado.getTitulo())
                    && topico.getMensaje().equals(topicoActualizado.getMensaje()));

            if (duplicado) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Ya existe un tópico con el mismo título y mensaje");
            }

            // Actualizar campos
            topico.setTitulo(topicoActualizado.getTitulo());
            topico.setMensaje(topicoActualizado.getMensaje());
            topico.setAutor(topicoActualizado.getAutor());
            topico.setCurso(topicoActualizado.getCurso());
            topico.setStatus(topicoActualizado.getStatus());
            // Nota: No actualizamos fechaCreacion, solo la información editable

            // Guardar cambios en BD
            Topico guardado = topicoRepository.save(topico);
            return ResponseEntity.ok(guardado);

        }).orElse(ResponseEntity.notFound().build());
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarTopico(@PathVariable Long id) {
        return topicoRepository.findById(id).map(topico -> {
            topicoRepository.delete(topico); // elimina el tópico de la BD
            return ResponseEntity.noContent().build(); // 204 No Content
        }).orElse(ResponseEntity.notFound().build()); // 404 si no existe
    }



}



