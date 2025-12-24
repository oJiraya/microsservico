package com.exemplo.pedidos;

public class PedidoReq {
    private Long usuarioId;
    private Long produtoId;
    private Integer quantidade;
    private Double valor;

    public Long getUsuarioId() { return usuarioId; }
    public Long getProdutoId() { return produtoId; }
    public Integer getQuantidade() { return quantidade; }
    public Double getValor() { return valor; }

    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public void setValor(Double valor) { this.valor = valor; }
}
