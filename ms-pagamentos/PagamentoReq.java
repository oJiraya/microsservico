package com.exemplo.pagamentos;

public class PagamentoReq {
    private Long pedidoId;
    private Double valor;

    public Long getPedidoId() { return pedidoId; }
    public Double getValor() { return valor; }

    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public void setValor(Double valor) { this.valor = valor; }
}
