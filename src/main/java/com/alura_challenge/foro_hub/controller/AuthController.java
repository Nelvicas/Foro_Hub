package com.alura_challenge.foro_hub.controller;

import com.alura_challenge.foro_hub.dto.UsuariosDTO;
import com.alura_challenge.foro_hub.model.Usuario;
import com.alura_challenge.foro_hub.service.TokenService;
import com.alura_challenge.foro_hub.service.UsuarioDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioDetailsService usuarioService;
    private final TokenService tokenService;

    public AuthController(UsuarioDetailsService usuarioService, TokenService tokenService) {
        this.usuarioService = usuarioService;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UsuariosDTO dto) {
        Usuario usuario = usuarioService.autenticar(dto.getUsername(), dto.getPassword());
        String token = tokenService.generarToken(usuario);
        return ResponseEntity.ok(token);
    }
}

