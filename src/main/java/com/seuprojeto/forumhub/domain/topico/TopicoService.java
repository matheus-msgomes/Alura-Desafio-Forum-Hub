package com.seuprojeto.forumhub.domain.topico;

import com.seuprojeto.forumhub.api.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TopicoService {

    private final TopicoRepository repo;

    public TopicoService(TopicoRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public TopicoResponseDTO criar(TopicoCreateDTO dto) {
        if (repo.existsByTituloAndMensagem(dto.titulo(), dto.mensagem())) {
            throw new IllegalArgumentException("Tópico duplicado (título+mensagem).");
        }
        var topico = Topico.builder()
                .titulo(dto.titulo())
                .mensagem(dto.mensagem())
                .autor(dto.autor())
                .curso(dto.curso())
                .status(StatusTopico.ABERTO)
                .build();
        var salvo = repo.save(topico);
        return toResponse(salvo);
    }

    public Page<TopicoResponseDTO> listar(String curso, Integer ano, Pageable pageable) {
        if (curso != null && !curso.isBlank() && ano != null) {
            var inicio = LocalDateTime.of(ano, 1, 1, 0, 0);
            var fim = LocalDateTime.of(ano, 12, 31, 23, 59, 59);
            return repo.findByCursoContainingIgnoreCaseAndDataCriacaoBetween(curso, inicio, fim, pageable)
                    .map(this::toResponse);
        }
        return repo.findAll(pageable).map(this::toResponse);
    }

    public TopicoResponseDTO detalhar(Long id) {
        var topico = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));
        return toResponse(topico);
    }

    @Transactional
    public TopicoResponseDTO atualizar(Long id, TopicoUpdateDTO dto) {
        var topico = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));

        if (repo.existsByTituloAndMensagem(dto.titulo(), dto.mensagem())
                && !(dto.titulo().equals(topico.getTitulo()) && dto.mensagem().equals(topico.getMensagem()))) {
            throw new IllegalArgumentException("Tópico duplicado (título+mensagem).");
        }

        topico.setTitulo(dto.titulo());
        topico.setMensagem(dto.mensagem());
        topico.setAutor(dto.autor());
        topico.setCurso(dto.curso());
        return toResponse(topico);
    }

    @Transactional
    public void excluir(Long id) {
        if (!repo.existsById(id)) throw new IllegalArgumentException("Tópico não encontrado");
        repo.deleteById(id);
    }

    private TopicoResponseDTO toResponse(Topico t) {
        return new TopicoResponseDTO(
                t.getId(), t.getTitulo(), t.getMensagem(),
                t.getDataCriacao(), t.getStatus(), t.getAutor(), t.getCurso()
        );
    }
}
