package com.exemplo.estoque;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/estoque")
public class EstoqueController {
    private final EstoqueService service;

    public EstoqueController(EstoqueService service) {
        this.service = service;
    }

    @PostMapping("/reservar")
    public Mono<Boolean> reservar(@RequestBody ReservaReq req) {
        return service.reservar(req);
    }
}
