package com.exemplo.estoque;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class EstoqueService {
    private final ProdutoRepo repo;

    public EstoqueService(ProdutoRepo repo) {
        this.repo = repo;
    }

    @CircuitBreaker(name = "estoqueCb", fallbackMethod = "fallbackReserva")
    public Mono<Boolean> reservar(ReservaReq req) {
        return Mono.fromSupplier(() -> {
            Produto p = repo.findById(req.getProdutoId()).orElse(null);
            if (p == null) return false;
            if (p.getQuantidade() == null) return false;
            if (req.getQuantidade() == null || req.getQuantidade() <= 0) return false;
            if (p.getQuantidade() < req.getQuantidade()) return false;

            p.setQuantidade(p.getQuantidade() - req.getQuantidade());
            repo.save(p);
            return true;
        });
    }

    public Mono<Boolean> fallbackReserva(ReservaReq req, Throwable t) {
        return Mono.just(false);
    }
}
