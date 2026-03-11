package com.example.ForumHubChallenge.domain.topico;

import com.example.ForumHubChallenge.domain.curso.Curso;
import com.example.ForumHubChallenge.domain.usuario.Usuario;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="topicos")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String mensagem;

    private LocalDateTime dataCriacao;

    private String estado;

    @ManyToOne
    private Usuario autor;

    @ManyToOne
    private Curso curso;
}
