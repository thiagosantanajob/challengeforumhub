package com.example.ForumHubChallenge.controller;

import com.example.ForumHubChallenge.domain.topico.Topico;
import com.example.ForumHubChallenge.repository.TopicoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody Topico topico){

        repository.save(topico);

        return ResponseEntity.ok(topico);
    }

    @GetMapping
    public List<Topico> listar(){
        return repository.findAll();
    }
}
