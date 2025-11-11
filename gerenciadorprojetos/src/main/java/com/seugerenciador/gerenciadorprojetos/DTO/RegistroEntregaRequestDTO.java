package com.seugerenciador.gerenciadorprojetos.DTO;

public record RegistroEntregaRequestDTO(
    Long idSubprojeto, 
    String nomeMaterial, 
    int quantidade
) {}