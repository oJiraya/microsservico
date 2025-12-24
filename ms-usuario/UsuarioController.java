package com.exemplo.usuarios;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/{id}/valido")
    public Mono<Boolean> valido(@PathVariable Long id) {
        return service.usuarioValido(id);
    }
}
