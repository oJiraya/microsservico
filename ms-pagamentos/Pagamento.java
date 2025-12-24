package com.exemplo.pagamentos;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_pagamentos")
public class Pagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pedidoId;
    private Double valor;
    private String status;

    public Long getId() { return id; }
    public Long getPedidoId() { return pedidoId; }
    public Double getValor() { return valor; }
    public String getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public void setValor(Double valor) { this.valor = valor; }
    public void setStatus(String status) { this.status = status; }
}
