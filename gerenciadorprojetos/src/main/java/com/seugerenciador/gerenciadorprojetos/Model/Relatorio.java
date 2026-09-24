package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "relatorios")
public class Relatorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String textoRelatorio;

    private LocalDateTime dataCriacao;

    private boolean lido = false; // Começa como "não lido"

    // Relacionamento: Muitos relatórios pertencem a UMA etapa
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etapa_id")
    private Subprojeto etapa;

    // Relacionamento: Muitos relatórios são escritos por UM autor (Operacional)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @PrePersist // Método do JPA: Antes de salvar, execute isto
    public void prePersist() {
        this.dataCriacao = LocalDateTime.now(); // Define a data de criação
    }
    
    // Construtor vazio
    public Relatorio() {}
    
    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTextoRelatorio() {
        return textoRelatorio;
    }

    public void setTextoRelatorio(String textoRelatorio) {
        this.textoRelatorio = textoRelatorio;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public boolean isLido() {
        return lido;
    }

    public void setLido(boolean lido) {
        this.lido = lido;
    }

    public Subprojeto getEtapa() {
        return etapa;
    }

    public void setEtapa(Subprojeto etapa) {
        this.etapa = etapa;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }
}