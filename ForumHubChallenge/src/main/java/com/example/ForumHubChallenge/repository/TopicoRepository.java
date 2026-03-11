package com.example.ForumHubChallenge.repository;

import com.example.ForumHubChallenge.domain.topico.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    boolean existsByTituloAndMensagem(String titulo,String mensagem);
}
