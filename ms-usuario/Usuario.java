package com.exemplo.usuarios;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private boolean ativo;

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public boolean isAtivo() { return ativo; }

    public void setId(Long id) { this.id = id; }
public void setNome(String nome) { this.nome = nome; }
public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
