package com.seuprojeto.forumhub.api.controller;

import com.seuprojeto.forumhub.api.dto.*;
import com.seuprojeto.forumhub.domain.topico.TopicoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService service;

    public TopicoController(TopicoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TopicoResponseDTO> criar(@RequestBody @Valid TopicoCreateDTO dto,
                                                   UriComponentsBuilder uriBuilder) {
        var criado = service.criar(dto);
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @GetMapping
    public Page<TopicoResponseDTO> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer ano,
            @PageableDefault(size = 10, sort = "dataCriacao", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return service.listar(curso, ano, pageable);
    }

    @GetMapping("/{id}")
    public TopicoResponseDTO detalhar(@PathVariable Long id) {
        return service.detalhar(id);
    }

    @PutMapping("/{id}")
    public TopicoResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid TopicoUpdateDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
