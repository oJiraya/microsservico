package com.exemplo.pedidos;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class PedidoService {
    private final PedidoRepo repo;
    private final ClientesExternos externos;

    public PedidoService(PedidoRepo repo, ClientesExternos externos) {
        this.repo = repo;
        this.externos = externos;
    }

    public Mono<Pedido> criar(PedidoReq req) {
        if (req.getUsuarioId() == null || req.getProdutoId() == null ||
                req.getQuantidade() == null || req.getQuantidade() <= 0 ||
                req.getValor() == null || req.getValor() <= 0) {
            return Mono.error(new RuntimeException("Invalido"));
        }

        Pedido p = new Pedido();
        p.setUsuarioId(req.getUsuarioId());
        p.setProdutoId(req.getProdutoId());
        p.setQuantidade(req.getQuantidade());
        p.setValor(req.getValor());
        p.setStatus("CRIADO");

        Pedido salvo = repo.save(p);

        return externos.validarUsuario(req.getUsuarioId())
                .flatMap(usuarioOk -> {
                    if (!usuarioOk) {
                        salvo.setStatus("REJEITADO_USUARIO");
                        repo.save(salvo);
                        return Mono.just(salvo);
                    }
                    return externos.reservarEstoque(req.getProdutoId(), req.getQuantidade());
                })
                .flatMap(estoqueOk -> {
                    if (salvo.getStatus().startsWith("REJEITADO")) return Mono.just(salvo);

                    if (!estoqueOk) {
                        salvo.setStatus("REJEITADO_ESTOQUE");
                        repo.save(salvo);
                        return Mono.just(salvo);
                    }

                    return externos.pagar(salvo.getId(), req.getValor())
                            .map(pagOk -> {
                                salvo.setStatus(pagOk ? "APROVADO" : "PENDENTE_PAGAMENTO");
                                repo.save(salvo);
                                return salvo;
                            });
                });
    }
}
