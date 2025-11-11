package com.seugerenciador.gerenciadorprojetos.Model;
/**
 * Define os níveis de permissão no sistema.
 * SUPERVISOR: Pode criar, editar e remover projetos.
 * OPERACIONAL: Pode ler projetos e adicionar registros de entrega.
 */
public enum NivelAcesso {
    SUPERVISOR,
    OPERACIONAL
}