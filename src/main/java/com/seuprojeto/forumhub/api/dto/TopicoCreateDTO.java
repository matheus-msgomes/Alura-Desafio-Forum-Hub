package com.seuprojeto.forumhub.api.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicoCreateDTO(
        @NotBlank String titulo,
        @NotBlank String mensagem,
        @NotBlank String autor,
        @NotBlank String curso
) {}
