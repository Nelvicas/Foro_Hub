
package com.alura_challenge.foro_hub.controller;

import com.alura_challenge.foro_hub.dto.UsuariosDTO;
import com.alura_challenge.foro_hub.model.Usuario;
import com.alura_challenge.foro_hub.service.UsuarioDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioDetailsService usuarioService;

    public UsuarioController(UsuarioDetailsService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> registrarUsuario(@RequestBody UsuariosDTO dto) {
        Usuario usuario = usuarioService.registrarUsuario(dto);
        return ResponseEntity.status(201).body(usuario);
    }
}
