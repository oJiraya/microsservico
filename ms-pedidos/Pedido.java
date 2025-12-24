package com.exemplo.pedidos;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long usuarioId;
    private Long produtoId;
    private Integer quantidade;
    private Double valor;
    private String status;

    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public Long getProdutoId() { return produtoId; }
    public Integer getQuantidade() { return quantidade; }
    public Double getValor() { return valor; }
    public String getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public void setProdutoId(Long produtoId) { this.produtoId = produtoId; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public void setValor(Double valor) { this.valor = valor; }
    public void setStatus(String status) { this.status = status; }
}
