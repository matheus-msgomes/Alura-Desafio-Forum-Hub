package com.seuprojeto.forumhub.api.dto;

import com.seuprojeto.forumhub.domain.topico.StatusTopico;

import java.time.LocalDateTime;

public record TopicoResponseDTO(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String autor,
        String curso
) {}
