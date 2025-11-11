package com.seugerenciador.gerenciadorprojetos.services;

import com.seugerenciador.gerenciadorprojetos.Model.*;
import com.seugerenciador.gerenciadorprojetos.Repository.RegistroEntregaRepository;
import com.seugerenciador.gerenciadorprojetos.Repository.SubprojetoRepository;
import com.seugerenciador.gerenciadorprojetos.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Gerencia o registro de entregas feitas por usuários operacionais.
 */
@Service
public class EntregaService {

    @Autowired
    private RegistroEntregaRepository registroEntregaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SubprojetoRepository subprojetoRepository;

    /**
     * Registra a entrega de um material para um subprojeto.
     * @param idUsuario O ID do usuário (Operacional) que está registrando.
     * @param idSubprojeto O subprojeto que está recebendo o material.
     * @param nomeMaterial O nome do material entregue.
     * @param quantidade A quantidade entregue.
     * @return O registro da entrega salvo.
     * @throws SecurityException Se o usuário não tiver permissão.
     */
    public RegistroEntrega registrarEntrega(Long idUsuario, Long idSubprojeto, String nomeMaterial, int quantidade) throws SecurityException {
        
        Usuario usuarioQueEstaAgindo = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado!"));

        // 1. A LÓGICA DE SEGURANÇA
        // Aqui, ambos podem registrar. O Supervisor pode fazer tudo.
        if (usuarioQueEstaAgindo.getNivel() != NivelAcesso.OPERACIONAL &&
            usuarioQueEstaAgindo.getNivel() != NivelAcesso.SUPERVISOR) {
            throw new SecurityException("Acesso negado: Você não tem permissão para registrar entregas.");
        }

        Subprojeto subprojeto = subprojetoRepository.findById(idSubprojeto)
                .orElseThrow(() -> new IllegalArgumentException("Subprojeto não encontrado!"));

        // 2. A LÓGICA DE NEGÓCIOS (A "Receita")
        RegistroEntrega novoRegistro = new RegistroEntrega();
        novoRegistro.setUsuarioResponsavel(usuarioQueEstaAgindo);
        novoRegistro.setSubprojetoDestino(subprojeto);
        novoRegistro.setNomeMaterialEntregue(nomeMaterial);
        novoRegistro.setQuantidadeEntregue(quantidade);
        // A data/hora é definida automaticamente pelo @PrePersist que criamos no Passo 2!

        // 3. Salvar no "Almoxarifado"
        return registroEntregaRepository.save(novoRegistro);
    }
}