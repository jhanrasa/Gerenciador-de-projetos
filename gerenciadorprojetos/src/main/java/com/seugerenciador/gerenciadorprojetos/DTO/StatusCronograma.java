package com.seugerenciador.gerenciadorprojetos.DTO;

/**
 * Um "record" (DTO) que representa a resposta de status do cronograma.
 * Sendo 'public' e estando no seu próprio arquivo,
 * ele agora é visível para o Controller e para o Service.
 */
public record StatusCronograma(String status, String mensagem) {}