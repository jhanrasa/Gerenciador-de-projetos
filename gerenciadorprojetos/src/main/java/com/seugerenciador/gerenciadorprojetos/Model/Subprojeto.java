package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "subprojetos") // Vamos continuar a chamar de "subprojetos" no BD
public class Subprojeto { // Mas no código, vamos tratar como "Etapa"
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private int tempoEstimadoHoras;
    
    // --- LIGAÇÕES ANTIGAS ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "projeto_pai_id")
    private Projeto projetoPai;

    @OneToMany(mappedBy = "subprojetoDono", cascade = CascadeType.ALL)
    private List<Material> materiaisNecessarios;
    
    @OneToMany(mappedBy = "subprojetoDestino", cascade = CascadeType.ALL)
    private List<RegistroEntrega> registrosDeEntrega;

    // --- NOVAS LIGAÇÕES (Passo 6) ---

    // Ligação para o Supervisor responsável por esta etapa
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supervisor_id")
    private Usuario supervisorResponsavel;

    // Lista de requisitos desta etapa
    @OneToMany(mappedBy = "etapa", cascade = CascadeType.ALL)
    private List<Requisito> requisitos;

    // Lista de observações desta etapa
    @OneToMany(mappedBy = "etapa", cascade = CascadeType.ALL)
    private List<Observacao> observacoes;

    // Lista de relatórios desta etapa
    @OneToMany(mappedBy = "etapa", cascade = CascadeType.ALL)
    private List<Relatorio> relatorios;
    
    // Construtor vazio
    public Subprojeto() {}
    
    // --- GETTERS E SETTERS ---
    // (Incluindo os novos)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTempoEstimadoHoras() {
        return tempoEstimadoHoras;
    }

    public void setTempoEstimadoHoras(int tempoEstimadoHoras) {
        this.tempoEstimadoHoras = tempoEstimadoHoras;
    }

    public Projeto getProjetoPai() {
        return projetoPai;
    }

    public void setProjetoPai(Projeto projetoPai) {
        this.projetoPai = projetoPai;
    }

    public List<Material> getMateriaisNecessarios() {
        return materiaisNecessarios;
    }

    public void setMateriaisNecessarios(List<Material> materiaisNecessarios) {
        this.materiaisNecessarios = materiaisNecessarios;
    }

    public List<RegistroEntrega> getRegistrosDeEntrega() {
        return registrosDeEntrega;
    }

    public void setRegistrosDeEntrega(List<RegistroEntrega> registrosDeEntrega) {
        this.registrosDeEntrega = registrosDeEntrega;
    }

    public Usuario getSupervisorResponsavel() {
        return supervisorResponsavel;
    }

    public void setSupervisorResponsavel(Usuario supervisorResponsavel) {
        this.supervisorResponsavel = supervisorResponsavel;
    }

    public List<Requisito> getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(List<Requisito> requisitos) {
        this.requisitos = requisitos;
    }

    public List<Observacao> getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(List<Observacao> observacoes) {
        this.observacoes = observacoes;
    }

    public List<Relatorio> getRelatorios() {
        return relatorios;
    }

    public void setRelatorios(List<Relatorio> relatorios) {
        this.relatorios = relatorios;
    }
}