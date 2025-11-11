package com.seugerenciador.gerenciadorprojetos.services;

import com.seugerenciador.gerenciadorprojetos.Model.*;
import com.seugerenciador.gerenciadorprojetos.Repository.ProjetoRepository;
import com.seugerenciador.gerenciadorprojetos.Repository.SubprojetoRepository;
import com.seugerenciador.gerenciadorprojetos.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

/**
 * Esta classe é o "Chefe de Cozinha" para todas as operações
 * de alto nível relacionadas a Projetos e Subprojetos.
 * É aqui que validamos a permissão (segurança).
 */
@Service // Diz ao Spring: "Isto é um componente de Serviço"
public class ProjetoService {

    // 1. Injeção de Dependência (Pedindo acesso aos "Almoxarifados")
    // O Spring vai automaticamente nos dar as ferramentas de repositório.
    @Autowired
    private ProjetoRepository projetoRepository;

    @Autowired
    private SubprojetoRepository subprojetoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // --- LÓGICA DO SUPERVISOR ---

    /**
     * Cria um novo projeto principal.
     * @param idUsuario O ID do usuário que está TENTANDO criar o projeto.
     * @param nomeProjeto O nome do novo projeto.
     * @param dataPrevista A data de término estimada.
     * @return O projeto salvo.
     * @throws SecurityException Se o usuário não for Supervisor.
     */
    public Projeto criarNovoProjeto(Long idUsuario, String nomeProjeto, LocalDate dataPrevista) throws SecurityException {
        
        // 2. A LÓGICA DE SEGURANÇA
        Usuario usuarioQueEstaAgindo = buscarUsuario(idUsuario);
        if (usuarioQueEstaAgindo.getNivel() != NivelAcesso.SUPERVISOR) {
            throw new SecurityException("Acesso negado: Apenas Supervisores podem criar projetos.");
        }

        // 3. A LÓGICA DE NEGÓCIOS (A "Receita")
        Projeto novoProjeto = new Projeto();
        novoProjeto.setNome(nomeProjeto);
        novoProjeto.setDataEntregaPrevista(dataPrevista); // Precisamos adicionar este campo
        novoProjeto.setDataInicio(LocalDate.now()); // O projeto começa agora

        // 4. Pedir ao "Almoxarifado" para salvar
        return projetoRepository.save(novoProjeto);
    }

    /**
     * Adiciona um Subprojeto a um Projeto principal.
     * @param idUsuario O ID do Supervisor.
     * @param idProjetoPai O projeto onde o subprojeto será adicionado.
     * @param nomeSubprojeto O nome do novo subprojeto.
     * @return O subprojeto salvo.
     * @throws SecurityException Se não for Supervisor.
     */
    public Subprojeto adicionarSubprojeto(Long idUsuario, Long idProjetoPai, String nomeSubprojeto, int tempoHoras) throws SecurityException {
        
        Usuario usuarioQueEstaAgindo = buscarUsuario(idUsuario);
        if (usuarioQueEstaAgindo.getNivel() != NivelAcesso.SUPERVISOR) {
            throw new SecurityException("Acesso negado: Apenas Supervisores podem adicionar subprojetos.");
        }

        // Busca o projeto "pai"
        Projeto projetoPai = projetoRepository.findById(idProjetoPai)
                .orElseThrow(() -> new IllegalArgumentException("Projeto principal não encontrado!"));

        // Cria o subprojeto
        Subprojeto novoSubprojeto = new Subprojeto();
        novoSubprojeto.setNome(nomeSubprojeto);
        novoSubprojeto.setTempoEstimadoHoras(tempoHoras);
        novoSubprojeto.setProjetoPai(projetoPai); // Importante: Liga o filho ao pai

        return subprojetoRepository.save(novoSubprojeto);
    }

    /**
     * Remove um projeto (e todos os seus subprojetos, graças ao 'Cascade' do Passo 2).
     * @param idUsuario O ID do Supervisor.
     * @param idProjeto O ID do projeto a ser removido.
     * @throws SecurityException Se não for Supervisor.
     */
    public void removerProjeto(Long idUsuario, Long idProjeto) throws SecurityException {
        Usuario usuarioQueEstaAgindo = buscarUsuario(idUsuario);
        if (usuarioQueEstaAgindo.getNivel() != NivelAcesso.SUPERVISOR) {
            throw new SecurityException("Acesso negado: Apenas Supervisores podem remover projetos.");
        }

        if (projetoRepository.existsById(idProjeto)) {
            projetoRepository.deleteById(idProjeto);
        } else {
            throw new IllegalArgumentException("Projeto não encontrado!");
        }
    }

    // --- MÉTODOS AUXILIARES ---

    /**
     * Um método privado para buscar um usuário e garantir que ele existe.
     */
    private Usuario buscarUsuario(Long idUsuario) {
        return usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuário com ID " + idUsuario + " não encontrado!"));
    }

    /**
     * Lista todos os projetos principais.
     * Não há verificação de segurança aqui, pois
     * Operacionais podem ler projetos.
     */
    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }
}