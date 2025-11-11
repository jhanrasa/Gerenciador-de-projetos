package com.seugerenciador.gerenciadorprojetos.services;

import com.seugerenciador.gerenciadorprojetos.Model.Projeto;
import com.seugerenciador.gerenciadorprojetos.Repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.seugerenciador.gerenciadorprojetos.DTO.StatusCronograma;

import java.time.LocalDate;

@Service
public class CronogramaService {

    @Autowired
    private ProjetoRepository projetoRepository;

    /**
     * Verifica o status de um projeto (Atrasado ou Em Dia).
     * @param idProjeto O ID do projeto a verificar.
     * @return Um objeto simples (record) com o status e uma mensagem.
     */
    public StatusCronograma verificarStatusProjeto(Long idProjeto) {
        
        Projeto projeto = projetoRepository.findById(idProjeto)
                .orElseThrow(() -> new IllegalArgumentException("Projeto não encontrado!"));

        LocalDate hoje = LocalDate.now();
        LocalDate dataPrevista = projeto.getDataEntregaPrevista();

        // 1. A LÓGICA DE VERIFICAÇÃO (Simples)
        // (Em um sistema real, verificaríamos também se o projeto já foi concluído)
        
        if (dataPrevista == null) {
            return new StatusCronograma("INDETERMINADO", "O projeto não possui uma data de entrega prevista.");
        }

        if (hoje.isAfter(dataPrevista)) {
            // Se hoje é DEPOIS da data prevista, está atrasado.
            return new StatusCronograma("ATRASADO", "O projeto excedeu a data de entrega (" + dataPrevista + ")");
        } else {
            // Se hoje é antes ou o mesmo dia, está em dia.
            return new StatusCronograma("DENTRO DO CRONOGRAMA", "O projeto está dentro do prazo.");
        }
    }
}