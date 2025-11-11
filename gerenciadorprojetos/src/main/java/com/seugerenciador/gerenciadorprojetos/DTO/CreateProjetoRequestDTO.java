package com.seugerenciador.gerenciadorprojetos.DTO;

import java.time.LocalDate;

// Um "record" é um carrinho de dados simples e imutável.
public record CreateProjetoRequestDTO(
    String nome, 
    LocalDate dataPrevista
) {}