package com.exemplo.pedidos;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ClientesExternos {
    private final WebClient webClient;

    public ClientesExternos(WebClient webClient) {
        this.webClient = webClient;
    }

    @CircuitBreaker(name = "usuariosCb", fallbackMethod = "fallbackUsuario")
    public Mono<Boolean> validarUsuario(Long usuarioId) {
        return webClient.get()
                .uri("http://localhost:8081/usuarios/{id}/valido", usuarioId)
                .retrieve()
                .bodyToMono(Boolean.class);
    }

    public Mono<Boolean> fallbackUsuario(Long usuarioId, Throwable t) {
        return Mono.just(false);
    }

    @CircuitBreaker(name = "estoqueCb", fallbackMethod = "fallbackEstoque")
    public Mono<Boolean> reservarEstoque(Long produtoId, Integer quantidade) {
        ReservaReq req = new ReservaReq();
        req.setProdutoId(produtoId);
        req.setQuantidade(quantidade);

        return webClient.post()
                .uri("http://localhost:8082/estoque/reservar")
                .bodyValue(req)
                .retrieve()
                .bodyToMono(Boolean.class);
    }

    public Mono<Boolean> fallbackEstoque(Long produtoId, Integer quantidade, Throwable t) {
        return Mono.just(false);
    }

    @CircuitBreaker(name = "pagamentosCb", fallbackMethod = "fallbackPagamento")
    public Mono<Boolean> pagar(Long pedidoId, Double valor) {
        PagamentoReq req = new PagamentoReq();
        req.setPedidoId(pedidoId);
        req.setValor(valor);

        return webClient.post()
                .uri("http://localhost:8083/pagamentos/pagar")
                .bodyValue(req)
                .retrieve()
                .bodyToMono(Boolean.class);
    }

    public Mono<Boolean> fallbackPagamento(Long pedidoId, Double valor, Throwable t) {
        return Mono.just(false);
    }

    public static class ReservaReq {
        private Long produtoId;
        private Integer quantidade;

        public Long getProdutoId() { return produtoId; }
        public Integer getQuantidade() { return quantidade; }

        public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    }

    public static class PagamentoReq {
        private Long pedidoId;
        private Double valor;

        public Long getPedidoId() { return pedidoId; }
        public Double getValor() { return valor; }

        public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
        public void setValor(Double valor) { this.valor = valor; }
    }
}
