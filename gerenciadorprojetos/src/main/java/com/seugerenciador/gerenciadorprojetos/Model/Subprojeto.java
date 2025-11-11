package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "subprojetos")
public class Subprojeto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private int tempoEstimadoHoras;
    
    // Relacionamento: "Muitos" Subprojetos para "Um" Projeto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "projeto_pai_id") // A coluna no BD que guarda o ID do projeto pai
    private Projeto projetoPai;

    // Relacionamento: Um Subprojeto pode ter muitos Materiais
    @OneToMany(mappedBy = "subprojetoDono", cascade = CascadeType.ALL)
    private List<Material> materiaisNecessarios;
    
    // Relacionamento: Um Subprojeto pode ter muitos Registros de Entrega
    @OneToMany(mappedBy = "subprojetoDestino", cascade = CascadeType.ALL)
    private List<RegistroEntrega> registrosDeEntrega;
    
    // Construtor vazio
    public Subprojeto() {}

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getTempoEstimadoHoras() {
        return tempoEstimadoHoras;
    }

    public Projeto getProjetoPai() {
        return projetoPai;
    }

    public List<Material> getMateriaisNecessarios() {
        return materiaisNecessarios;
    }

    public List<RegistroEntrega> getRegistrosDeEntrega() {
        return registrosDeEntrega;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTempoEstimadoHoras(int tempoEstimadoHoras) {
        this.tempoEstimadoHoras = tempoEstimadoHoras;
    }

    public void setProjetoPai(Projeto projetoPai) {
        this.projetoPai = projetoPai;
    }

    public void setMateriaisNecessarios(List<Material> materiaisNecessarios) {
        this.materiaisNecessarios = materiaisNecessarios;
    }

    public void setRegistrosDeEntrega(List<RegistroEntrega> registrosDeEntrega) {
        this.registrosDeEntrega = registrosDeEntrega;
    }
    
}