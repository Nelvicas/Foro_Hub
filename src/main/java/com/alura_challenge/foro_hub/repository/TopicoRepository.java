package com.alura_challenge.foro_hub.repository;

import com.alura_challenge.foro_hub.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    boolean existsByTituloAndMensaje(String titulo, String mensaje);



    List<Topico> findByCursoAndFechaCreacionBetween(String curso, LocalDateTime inicio, LocalDateTime fin);

}
