package com.seugerenciador.gerenciadorprojetos.Model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "usuarios")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    
    @Column(unique = true)
    private String login;
    
    private String senha;
    
    @Enumerated(EnumType.STRING)
    private NivelAcesso nivel;
    
    @OneToMany(mappedBy = "usuarioResponsavel")
    private List<RegistroEntrega> entregasFeitas;

    // --- NOVA LIGAÇÃO (Passo 6) ---
    // Lista de etapas que este usuário (Supervisor) é responsável
    @OneToMany(mappedBy = "supervisorResponsavel")
    private List<Subprojeto> etapasResponsaveis;
    
    // Construtor vazio
    public Usuario() {}

    // --- GETTERS E SETTERS ---
    // (Incluindo o novo)
    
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

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public NivelAcesso getNivel() {
        return nivel;
    }

    public void setNivel(NivelAcesso nivel) {
        this.nivel = nivel;
    }

    public List<RegistroEntrega> getEntregasFeitas() {
        return entregasFeitas;
    }

    public void setEntregasFeitas(List<RegistroEntrega> entregasFeitas) {
        this.entregasFeitas = entregasFeitas;
    }

    public List<Subprojeto> getEtapasResponsaveis() {
        return etapasResponsaveis;
    }

    public void setEtapasResponsaveis(List<Subprojeto> etapasResponsaveis) {
        this.etapasResponsaveis = etapasResponsaveis;
    }
}