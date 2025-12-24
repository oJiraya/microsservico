package com.exemplo.pagamentos;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {
    private final PagamentoService service;

    public PagamentoController(PagamentoService service) {
        this.service = service;
    }

    @PostMapping("/pagar")
    public Mono<Boolean> pagar(@RequestBody PagamentoReq req) {
        return service.pagar(req);
    }
}
