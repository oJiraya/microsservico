package com.exemplo.usuarios;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UsuarioService {
    private final UsuarioRepo repo;

    public UsuarioService(UsuarioRepo repo) {
    this.repo = repo;
}

@CircuitBreaker(name = "usuarioCb", fallbackMethod = "fallbackValido")
public Mono<Boolean> usuarioValido(Long id) {
    return Mono.fromSupplier(() -> repo.findById(id).map(Usuario::isAtivo).orElse(false));
}

public Mono<Boolean> fallbackValido(Long id, Throwable t) {
    return Mono.just(false);
}
}
