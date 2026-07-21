package br.com.cotiinformatica.api_agenda.dtos;

import java.util.UUID;

public record CategoriaResponse(
        UUID id,
        String nome
) {
}