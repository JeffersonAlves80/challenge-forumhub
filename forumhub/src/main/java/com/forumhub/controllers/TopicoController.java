package com.forumhub.controllers;

import com.forumhub.models.Topico;
import com.forumhub.repositories.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository topicoRepository;

    @GetMapping
    public List<Topico> listarTopicos() {
        return topicoRepository.findAll();
    }

    @PostMapping
    public ResponseEntity criarTopico(@RequestBody @Valid Topico topico) {
        topicoRepository.save(topico);
        return ResponseEntity.ok().build();
    }

    // Outros métodos para atualizar e deletar
}