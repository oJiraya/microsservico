package com.exemplo.pagamentos;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class PagamentoService {
    private final PagamentoRepo repo;

    public PagamentoService(PagamentoRepo repo) {
        this.repo = repo;
    }

    @CircuitBreaker(name = "pagamentoCb", fallbackMethod = "fallbackPagar")
    public Mono<Boolean> pagar(PagamentoReq req) {
        return Mono.fromSupplier(() -> {
            if (req.getValor() == null || req.getValor() <= 0) return false;

            boolean aprovado = req.getValor() <= 1000.0;

            Pagamento p = new Pagamento();
            p.setPedidoId(req.getPedidoId());
            p.setValor(req.getValor());
            p.setStatus(aprovado ? "APROVADO" : "RECUSADO");
            repo.save(p);

            if (!aprovado) throw new RuntimeException("Recusado");
            return true;
        });
    }

    public Mono<Boolean> fallbackPagar(PagamentoReq req, Throwable t) {
        Pagamento p = new Pagamento();
        p.setPedidoId(req.getPedidoId());
        p.setValor(req.getValor());
        p.setStatus("PENDENTE");
        repo.save(p);
        return Mono.just(false);
    }
}
